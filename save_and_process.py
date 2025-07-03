#!/usr/bin/env python3
"""
Script to save and process the uploaded certificate image
"""

import base64
import sys
import os
from io import BytesIO
from PIL import Image
import subprocess

def save_image_from_conversation():
    """
    Save the uploaded image to the workspace
    Since this is from a conversation, we'll create a placeholder image for now
    and provide instructions for the user to save their image
    """
    # For demonstration, we'll create instructions
    print("Please save your certificate image as 'certificate.jpg' in the current directory")
    print("Then run: python3 enhance_image.py certificate.jpg")
    return None

def check_for_image_files():
    """
    Check for common image file extensions in the current directory
    """
    image_extensions = ['.jpg', '.jpeg', '.png', '.bmp', '.tiff', '.webp']
    image_files = []
    
    for file in os.listdir('.'):
        if any(file.lower().endswith(ext) for ext in image_extensions):
            image_files.append(file)
    
    return image_files

def main():
    print("Certificate Image Enhancement Tool")
    print("=" * 40)
    
    # Check for existing image files
    image_files = check_for_image_files()
    
    if image_files:
        print(f"Found image files: {', '.join(image_files)}")
        
        # Use the first image file found
        input_image = image_files[0]
        print(f"Processing: {input_image}")
        
        # Run the enhancement script
        try:
            result = subprocess.run([
                'python3', 'enhance_image.py', input_image, 
                '--output', 'certificate_enhanced'
            ], capture_output=True, text=True)
            
            if result.returncode == 0:
                print("✓ Image enhancement completed successfully!")
                print(result.stdout)
            else:
                print("✗ Error during enhancement:")
                print(result.stderr)
                
        except Exception as e:
            print(f"Error running enhancement script: {str(e)}")
    
    else:
        print("No image files found in the current directory.")
        print("\nTo process your certificate image:")
        print("1. Save your image file (jpg, png, etc.) in this directory")
        print("2. Run: python3 enhance_image.py [your_image_filename]")
        print("3. Or run: python3 save_and_process.py again")
        
        # Let's try to create a sample with the uploaded image data
        # Since we can't directly access the uploaded image from conversation,
        # we'll provide alternative methods
        
        print("\nAlternative method:")
        print("Use this command directly: python3 enhance_image.py [image_path]")

if __name__ == "__main__":
    main()