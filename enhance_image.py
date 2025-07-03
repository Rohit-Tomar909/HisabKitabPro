#!/usr/bin/env python3
"""
Image Enhancement and PDF Conversion Script
Enhances document images and converts them to PDF format
"""

import cv2
import numpy as np
from PIL import Image, ImageEnhance, ImageFilter
import argparse
import os
import sys

def enhance_document_image(image_path, output_path=None):
    """
    Enhance a document image for better readability
    """
    print(f"Processing image: {image_path}")
    
    # Read image using OpenCV
    img = cv2.imread(image_path)
    if img is None:
        print(f"Error: Could not load image from {image_path}")
        return None
    
    # Convert to RGB for PIL processing
    img_rgb = cv2.cvtColor(img, cv2.COLOR_BGR2RGB)
    pil_img = Image.fromarray(img_rgb)
    
    print("Applying image enhancements...")
    
    # 1. Increase contrast
    contrast_enhancer = ImageEnhance.Contrast(pil_img)
    enhanced_img = contrast_enhancer.enhance(1.3)  # Increase contrast by 30%
    
    # 2. Increase brightness slightly
    brightness_enhancer = ImageEnhance.Brightness(enhanced_img)
    enhanced_img = brightness_enhancer.enhance(1.1)  # Increase brightness by 10%
    
    # 3. Increase sharpness for better text readability
    sharpness_enhancer = ImageEnhance.Sharpness(enhanced_img)
    enhanced_img = sharpness_enhancer.enhance(1.5)  # Increase sharpness by 50%
    
    # 4. Apply unsharp mask for additional sharpening
    enhanced_img = enhanced_img.filter(ImageFilter.UnsharpMask(radius=1, percent=150, threshold=3))
    
    # Convert back to OpenCV format for additional processing
    enhanced_cv = cv2.cvtColor(np.array(enhanced_img), cv2.COLOR_RGB2BGR)
    
    # 5. Apply bilateral filter to reduce noise while preserving edges
    denoised = cv2.bilateralFilter(enhanced_cv, 9, 75, 75)
    
    # 6. Apply adaptive histogram equalization to improve contrast
    # Convert to LAB color space
    lab = cv2.cvtColor(denoised, cv2.COLOR_BGR2LAB)
    l, a, b = cv2.split(lab)
    
    # Apply CLAHE to the L channel
    clahe = cv2.createCLAHE(clipLimit=2.0, tileGridSize=(8, 8))
    l = clahe.apply(l)
    
    # Merge channels and convert back to BGR
    enhanced_cv = cv2.merge([l, a, b])
    enhanced_cv = cv2.cvtColor(enhanced_cv, cv2.COLOR_LAB2BGR)
    
    # Convert final result back to PIL
    final_img = Image.fromarray(cv2.cvtColor(enhanced_cv, cv2.COLOR_BGR2RGB))
    
    # Save enhanced image
    if output_path is None:
        base_name = os.path.splitext(image_path)[0]
        output_path = f"{base_name}_enhanced.jpg"
    
    # Save with high quality
    final_img.save(output_path, 'JPEG', quality=95, optimize=True)
    print(f"Enhanced image saved to: {output_path}")
    
    return output_path

def create_pdf_from_image(image_path, pdf_path=None):
    """
    Convert enhanced image to PDF
    """
    if pdf_path is None:
        base_name = os.path.splitext(image_path)[0]
        pdf_path = f"{base_name}.pdf"
    
    print(f"Converting to PDF: {pdf_path}")
    
    # Open the image
    img = Image.open(image_path)
    
    # Convert to RGB if necessary
    if img.mode != 'RGB':
        img = img.convert('RGB')
    
    # Save as PDF
    img.save(pdf_path, 'PDF', resolution=300.0, quality=95, optimize=True)
    print(f"PDF created: {pdf_path}")
    
    return pdf_path

def main():
    parser = argparse.ArgumentParser(description='Enhance document image and convert to PDF')
    parser.add_argument('input_image', help='Path to input image file')
    parser.add_argument('--output', '-o', help='Output filename (without extension)')
    parser.add_argument('--skip-enhancement', action='store_true', 
                       help='Skip enhancement and only convert to PDF')
    
    args = parser.parse_args()
    
    if not os.path.exists(args.input_image):
        print(f"Error: Input file '{args.input_image}' not found")
        sys.exit(1)
    
    # Determine output paths
    if args.output:
        enhanced_path = f"{args.output}_enhanced.jpg"
        pdf_path = f"{args.output}.pdf"
    else:
        base_name = os.path.splitext(args.input_image)[0]
        enhanced_path = f"{base_name}_enhanced.jpg"
        pdf_path = f"{base_name}_enhanced.pdf"
    
    try:
        if args.skip_enhancement:
            # Use original image for PDF conversion
            image_for_pdf = args.input_image
        else:
            # Enhance the image first
            image_for_pdf = enhance_document_image(args.input_image, enhanced_path)
            if image_for_pdf is None:
                sys.exit(1)
        
        # Create PDF
        create_pdf_from_image(image_for_pdf, pdf_path)
        
        print("\nProcess completed successfully!")
        print(f"Enhanced image: {enhanced_path}")
        print(f"PDF file: {pdf_path}")
        
    except Exception as e:
        print(f"Error during processing: {str(e)}")
        sys.exit(1)

if __name__ == "__main__":
    main()