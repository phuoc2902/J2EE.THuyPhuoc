package PKT.J2EE.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileUploadService {
	@Value("${pkt.upload.dir}")
	private String uploadDir;

	public String uploadFile(MultipartFile file) throws IOException {
		// Tạo thư mục uploads nếu chưa tồn tại
		Path uploadPath = Paths.get(uploadDir);
		if (!Files.exists(uploadPath)) {
			Files.createDirectories(uploadPath);
		}

		// Tạo tên file duy nhất
		String originalFilename = file.getOriginalFilename();
		String fileExtension = originalFilename != null ? originalFilename.substring(originalFilename.lastIndexOf(".")) : ".jpg";
		String uniqueFilename = UUID.randomUUID() + fileExtension;

		// Lưu file
		Path filePath = uploadPath.resolve(uniqueFilename);
		Files.write(filePath, file.getBytes());

		// Trả về URL
		return "/images/" + uniqueFilename;
	}
}
