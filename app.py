#!/usr/bin/env python3
"""
Web Interface for Certificate Image Enhancement
"""

from flask import Flask, request, render_template, send_file, flash, redirect, url_for
import os
import cv2
import numpy as np
from PIL import Image, ImageEnhance, ImageFilter
from werkzeug.utils import secure_filename
import io
import base64

app = Flask(__name__)
app.secret_key = 'certificate_enhancement_secret_key'
app.config['MAX_CONTENT_LENGTH'] = 16 * 1024 * 1024  # 16MB max file size

UPLOAD_FOLDER = 'uploads'
OUTPUT_FOLDER = 'outputs'
ALLOWED_EXTENSIONS = {'png', 'jpg', 'jpeg', 'gif', 'bmp', 'tiff', 'webp'}

# Create directories if they don't exist
os.makedirs(UPLOAD_FOLDER, exist_ok=True)
os.makedirs(OUTPUT_FOLDER, exist_ok=True)

def allowed_file(filename):
    return '.' in filename and filename.rsplit('.', 1)[1].lower() in ALLOWED_EXTENSIONS

def enhance_image(image_path):
    """
    Enhanced version of the image processing function for web interface
    """
    try:
        # Read image using OpenCV
        img = cv2.imread(image_path)
        if img is None:
            return None, "Could not load image"
        
        # Convert to RGB for PIL processing
        img_rgb = cv2.cvtColor(img, cv2.COLOR_BGR2RGB)
        pil_img = Image.fromarray(img_rgb)
        
        # 1. Increase contrast
        contrast_enhancer = ImageEnhance.Contrast(pil_img)
        enhanced_img = contrast_enhancer.enhance(1.3)
        
        # 2. Increase brightness slightly
        brightness_enhancer = ImageEnhance.Brightness(enhanced_img)
        enhanced_img = brightness_enhancer.enhance(1.1)
        
        # 3. Increase sharpness for better text readability
        sharpness_enhancer = ImageEnhance.Sharpness(enhanced_img)
        enhanced_img = sharpness_enhancer.enhance(1.5)
        
        # 4. Apply unsharp mask for additional sharpening
        enhanced_img = enhanced_img.filter(ImageFilter.UnsharpMask(radius=1, percent=150, threshold=3))
        
        # Convert back to OpenCV format for additional processing
        enhanced_cv = cv2.cvtColor(np.array(enhanced_img), cv2.COLOR_RGB2BGR)
        
        # 5. Apply bilateral filter to reduce noise while preserving edges
        denoised = cv2.bilateralFilter(enhanced_cv, 9, 75, 75)
        
        # 6. Apply adaptive histogram equalization
        lab = cv2.cvtColor(denoised, cv2.COLOR_BGR2LAB)
        l, a, b = cv2.split(lab)
        
        clahe = cv2.createCLAHE(clipLimit=2.0, tileGridSize=(8, 8))
        l = clahe.apply(l)
        
        enhanced_cv = cv2.merge([l, a, b])
        enhanced_cv = cv2.cvtColor(enhanced_cv, cv2.COLOR_LAB2BGR)
        
        # Convert final result back to PIL
        final_img = Image.fromarray(cv2.cvtColor(enhanced_cv, cv2.COLOR_BGR2RGB))
        
        return final_img, None
        
    except Exception as e:
        return None, str(e)

@app.route('/')
def index():
    return render_template('index.html')

@app.route('/upload', methods=['POST'])
def upload_file():
    if 'file' not in request.files:
        flash('No file selected')
        return redirect(request.url)
    
    file = request.files['file']
    if file.filename == '':
        flash('No file selected')
        return redirect(request.url)
    
    if file and allowed_file(file.filename):
        filename = secure_filename(file.filename)
        input_path = os.path.join(UPLOAD_FOLDER, filename)
        file.save(input_path)
        
        # Process the image
        enhanced_img, error = enhance_image(input_path)
        
        if error:
            flash(f'Error processing image: {error}')
            return redirect(url_for('index'))
        
        # Save enhanced image
        enhanced_filename = f"enhanced_{filename}"
        enhanced_path = os.path.join(OUTPUT_FOLDER, enhanced_filename)
        enhanced_img.save(enhanced_path, 'JPEG', quality=95, optimize=True)
        
        # Create PDF
        pdf_filename = f"enhanced_{os.path.splitext(filename)[0]}.pdf"
        pdf_path = os.path.join(OUTPUT_FOLDER, pdf_filename)
        
        # Convert to RGB if necessary for PDF
        if enhanced_img.mode != 'RGB':
            enhanced_img = enhanced_img.convert('RGB')
        enhanced_img.save(pdf_path, 'PDF', resolution=300.0, quality=95, optimize=True)
        
        return render_template('result.html', 
                             original_filename=filename,
                             enhanced_filename=enhanced_filename,
                             pdf_filename=pdf_filename)
    
    flash('Invalid file type. Please upload an image file.')
    return redirect(url_for('index'))

@app.route('/download/<filename>')
def download_file(filename):
    return send_file(os.path.join(OUTPUT_FOLDER, filename), as_attachment=True)

if __name__ == '__main__':
    app.run(debug=True, host='0.0.0.0', port=5000)