# Certificate Image Enhancement Tool

A powerful Python-based tool for enhancing document images (particularly certificates) and converting them to high-quality PDFs. This tool applies advanced image processing techniques to improve readability, contrast, and overall quality of scanned documents.

## 🌟 Features

- **Advanced Image Enhancement**: Multiple enhancement techniques including:
  - Contrast adjustment (30% increase)
  - Brightness optimization (10% increase)  
  - Text sharpening (50% increase)
  - Unsharp mask filtering for crisp edges
  - Bilateral noise reduction
  - Adaptive histogram equalization
  
- **PDF Conversion**: Converts enhanced images to high-quality PDFs (300 DPI)
- **Web Interface**: Beautiful, modern web interface for easy image upload
- **Command Line Tool**: Direct command-line processing for batch operations
- **Multiple Formats**: Supports JPG, PNG, TIFF, WebP, BMP, and more
- **Drag & Drop**: Intuitive drag-and-drop functionality

## 📁 Project Structure

```
certificate-enhancer/
├── app.py                 # Flask web application
├── enhance_image.py       # Command-line image enhancement script
├── save_and_process.py    # Automated processing script
├── requirements.txt       # Python dependencies
├── templates/            
│   ├── index.html        # Main upload page
│   └── result.html       # Results page with download links
├── uploads/              # Uploaded images directory
├── outputs/              # Enhanced images and PDFs directory
└── README.md             # This documentation
```

## 🚀 Quick Start

### Method 1: Web Interface (Recommended)

1. **Start the web application:**
   ```bash
   python3 app.py
   ```

2. **Open your browser and go to:**
   ```
   http://localhost:5000
   ```

3. **Upload your certificate image:**
   - Click the upload area or drag & drop your image
   - Supported formats: JPG, PNG, TIFF, WebP, BMP
   - Maximum file size: 16MB

4. **Download your enhanced files:**
   - Enhanced image (high-quality JPG)
   - PDF document (300 DPI, professional quality)

### Method 2: Command Line

1. **Process a single image:**
   ```bash
   python3 enhance_image.py your_certificate.jpg
   ```

2. **Process with custom output name:**
   ```bash
   python3 enhance_image.py certificate.jpg --output enhanced_certificate
   ```

3. **Skip enhancement and only convert to PDF:**
   ```bash
   python3 enhance_image.py certificate.jpg --skip-enhancement
   ```

## 🛠️ Installation

### Prerequisites

- Python 3.7 or higher
- pip package manager

### Install Dependencies

```bash
pip install -r requirements.txt
```

**Dependencies:**
- OpenCV (`opencv-python==4.8.1.78`)
- Pillow (`Pillow==10.0.1`) 
- NumPy (`numpy==1.24.3`)
- Flask (`Flask==3.1.1`) - for web interface

### Alternative Installation (if pip fails)

```bash
# Install with override flag
pip install --break-system-packages opencv-python Pillow numpy Flask
```

## 🔧 Technical Details

### Image Enhancement Process

1. **Contrast Enhancement**: Increases contrast by 30% to make text more distinct
2. **Brightness Optimization**: Slight brightness increase (10%) for better visibility
3. **Sharpening**: 50% sharpness increase for crisp text edges
4. **Unsharp Mask**: Advanced edge enhancement technique
5. **Noise Reduction**: Bilateral filtering to remove artifacts while preserving details
6. **Histogram Equalization**: CLAHE (Contrast Limited Adaptive Histogram Equalization)

### PDF Output

- **Resolution**: 300 DPI for professional printing
- **Quality**: 95% JPEG quality for optimal file size
- **Color Space**: RGB color model
- **Optimization**: Built-in compression optimization

## 📊 Usage Examples

### Before and After

The tool significantly improves:
- Text clarity and readability
- Overall document contrast
- Color balance and brightness
- Edge definition
- Noise reduction

### Supported Use Cases

- Academic certificates and diplomas
- Professional certifications
- Identity documents
- Legal documents
- Historical document preservation
- Archival purposes

## 🌐 Web Interface Features

- **Modern UI**: Clean, responsive design with gradient backgrounds
- **Drag & Drop**: Intuitive file upload experience
- **Real-time Feedback**: Instant file selection confirmation
- **Progress Indication**: Clear success/error messaging
- **Download Management**: Organized download links for both formats
- **Mobile Friendly**: Responsive design for all device sizes

## 🚨 Troubleshooting

### Common Issues

1. **"No module named cv2"**
   ```bash
   pip install --break-system-packages opencv-python
   ```

2. **"PIL import error"**
   ```bash
   pip install --break-system-packages Pillow
   ```

3. **Permission denied on Linux/Mac**
   ```bash
   sudo pip install -r requirements.txt
   ```

4. **Web interface not loading**
   - Check if port 5000 is available
   - Try running on different port: `python3 app.py --port 8080`

### Performance Tips

- For best results, use images with resolution of at least 1000x1000 pixels
- Supported formats in order of quality: PNG > TIFF > JPG > WebP > BMP
- For batch processing, use the command-line tool instead of web interface

## 📝 Command Line Options

```bash
python3 enhance_image.py [options] input_image

Options:
  input_image              Path to input image file
  --output, -o            Output filename (without extension)
  --skip-enhancement      Skip enhancement and only convert to PDF
  --help                  Show help message
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## 📄 License

This project is open source and available under the MIT License.

## 🔗 Additional Resources

- [OpenCV Documentation](https://docs.opencv.org/)
- [Pillow Documentation](https://pillow.readthedocs.io/)
- [Flask Documentation](https://flask.palletsprojects.com/)

---

**Note**: This tool is designed for legitimate document enhancement purposes. Please ensure you have proper authorization before processing any documents that are not your own.