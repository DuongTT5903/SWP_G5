package Controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import jakarta.servlet.http.Part;

public class FileUploadHelper {
    
    public static String saveFile(Part filePart, String fileName, jakarta.servlet.ServletContext servletContext) {
        try {
            // Always use absolute path to G3/web/uploads
            String uploadPath = "D:\\PE CSD\\G3\\web\\uploads";
            
            // Check if directory exists and is writable
            File uploadDir = new File(uploadPath);
            
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            
            // Save file
            File uploadedFile = new File(uploadPath + File.separator + fileName);
            
            // Try Method 1: filePart.write() first
            try {
                filePart.write(uploadedFile.getAbsolutePath());
            } catch (Exception e) {
                // Try Method 2: InputStream copy
                try (InputStream input = filePart.getInputStream();
                     FileOutputStream output = new FileOutputStream(uploadedFile)) {
                    byte[] buffer = new byte[4096];
                    int length;
                    while ((length = input.read(buffer)) > 0) {
                        output.write(buffer, 0, length);
                    }
                } catch (Exception e2) {
                    throw e2;
                }
            }
            
            // Verify file was saved
            if (uploadedFile.exists()) {
                return "uploads/" + fileName; // Return relative path for database
            } else {
                return null;
            }
            
        } catch (Exception e) {
            return null;
        }
    }
} 