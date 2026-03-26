package PKT.J2EE.config;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import PKT.J2EE.model.Category;
import PKT.J2EE.model.Product;
import PKT.J2EE.repository.CategoryRepository;
import PKT.J2EE.repository.ProductRepository;

@Component
@RequiredArgsConstructor
public class ProductDataLoader implements CommandLineRunner {
	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;

	@Override
	public void run(String... args) throws Exception {
		// Luôn xóa products cũ
		productRepository.deleteAll();
		
		// Lấy tất cả categories
		List<Category> categories = categoryRepository.findAll();
		Map<String, String> categoryMap = new HashMap<>();
		for (Category cat : categories) {
			categoryMap.put(cat.getName(), cat.getId());
		}

			List<Product> products = new ArrayList<>();

			// Laptop
			String laptopCatId = categoryMap.get("Laptop");
			products.add(Product.builder()
					.name("Laptop MacBook Pro 14\" M3 Pro 2024")
					.description("Apple MacBook Pro 14 inch với chip M3 Pro, 18GB RAM, 512GB SSD. Hiệu năng mạnh mẽ cho chuyên nghiệp.")
					.price(30000000.0)
					.category(laptopCatId)
					.imageUrl("")
					.build());
			products.add(Product.builder()
					.name("Laptop ASUS ROG Zephyrus G16 RTX 4090")
					.description("Gaming laptop cao cấp với RTX 4090, Intel Core i9, 32GB RAM, màn hình 240Hz. Thiết kế mỏng nhẹ.")
					.price(28000000.0)
					.category(laptopCatId)
					.imageUrl("https://via.placeholder.com/300?text=ASUS+ROG+Zephyrus")
					.build());
			products.add(Product.builder()
					.name("Laptop Dell XPS 15 i7 RTX 4070")
					.description("Laptop đa năng với Intel i7 gen 13, RTX 4070, 16GB RAM, màn hình 4K OLED 15.6 inch.")
					.price(25000000.0)
					.category(laptopCatId)
					.imageUrl("https://via.placeholder.com/300?text=Dell+XPS+15")
					.build());
			products.add(Product.builder()
					.name("Laptop Lenovo ThinkPad X1 Carbon Gen 11")
					.description("Laptop doanh nhân với Intel Core i7, 16GB RAM, SSD 512GB. Bàn phím tốt, pin bền 15 giờ.")
					.price(22000000.0)
					.category(laptopCatId)
					.imageUrl("https://via.placeholder.com/300?text=Lenovo+ThinkPad")
					.build());
			products.add(Product.builder()
					.name("Laptop HP Envy 15 Ryzen 7 RTX 4050")
					.description("Laptop mỏng với AMD Ryzen 7, RTX 4050, 16GB RAM, màn hình 2.5K 120Hz.")
					.price(20000000.0)
					.category(laptopCatId)
					.imageUrl("https://via.placeholder.com/300?text=HP+Envy+15")
					.build());

			// Desktop
			String desktopCatId = categoryMap.get("Desktop");
			products.add(Product.builder()
					.name("PC Gaming RTX 4090 i9 13900KS")
					.description("Gaming PC cao cấp với i9 13900KS, RTX 4090, 64GB RAM, 2TB SSD NVMe. Hiệu năng vô địch.")
					.price(35000000.0)
					.category(desktopCatId)
					.imageUrl("https://via.placeholder.com/300?text=Gaming+PC+RTX4090")
					.build());
			products.add(Product.builder()
					.name("Workstation Dell Precision 5680")
					.description("Workstation chuyên nghiệp với Intel Xeon W, RTX 5880 Ada, 128GB RAM. Dành cho 3D rendering, video.")
					.price(30000000.0)
					.category(desktopCatId)
					.imageUrl("https://via.placeholder.com/300?text=Dell+Precision")
					.build());
			products.add(Product.builder()
					.name("iMac 24 inch M3 2024")
					.description("Apple iMac 24 inch với chip M3, 8GB RAM, 256GB SSD. Thiết kế đẹp, màn hình Retina xịn.")
					.price(28000000.0)
					.category(desktopCatId)
					.imageUrl("https://via.placeholder.com/300?text=iMac+24+M3")
					.build());
			products.add(Product.builder()
					.name("PC ASUS Gaming ProArt RTX 4080")
					.description("Desktop chuyên dụng ASUS với RTX 4080, i7 13700K, 32GB RAM, 1TB SSD.")
					.price(25000000.0)
					.category(desktopCatId)
					.imageUrl("https://via.placeholder.com/300?text=ASUS+ProArt")
					.build());
			products.add(Product.builder()
					.name("Lenovo Legion Tower RTX 4070 Ti")
					.description("Gaming PC với AMD Ryzen 7 5800X3D, RTX 4070 Ti, 32GB RAM. Giá tốt cho hiệu năng.")
					.price(18000000.0)
					.category(desktopCatId)
					.imageUrl("https://via.placeholder.com/300?text=Lenovo+Legion")
					.build());

			// Android Phone
			String androidCatId = categoryMap.get("Android");
			products.add(Product.builder()
					.name("Samsung Galaxy S24 Ultra 512GB")
					.description("Flagship Samsung mới nhất với chip Snapdragon 8 Gen 3, camera 200MP, màn hình 6.8\" 120Hz.")
					.price(25000000.0)
					.category(androidCatId)
					.imageUrl("https://via.placeholder.com/300?text=Galaxy+S24+Ultra")
					.build());
			products.add(Product.builder()
					.name("Samsung Galaxy Z Fold 6 512GB")
					.description("Flagship gập Samsung với chip Snapdragon 8 Gen 3, 2 màn hình AMOLED 120Hz, hinge cải tiến.")
					.price(35000000.0)
					.category(androidCatId)
					.imageUrl("https://via.placeholder.com/300?text=Galaxy+Z+Fold+6")
					.build());
			products.add(Product.builder()
					.name("Google Pixel 9 Pro XL 256GB")
					.description("Google Pixel 9 Pro XL mới nhất, chip Tensor G4, camera AI hay, màn hình 6.8\" LTPO.")
					.price(23000000.0)
					.category(androidCatId)
					.imageUrl("https://via.placeholder.com/300?text=Pixel+9+Pro+XL")
					.build());
			products.add(Product.builder()
					.name("OnePlus 13 256GB Midnight Black")
					.description("OnePlus 13 với chip Snapdragon 8 Gen 3 Leading, 12GB RAM, 256GB storage, sạc 100W.")
					.price(18000000.0)
					.category(androidCatId)
					.imageUrl("https://via.placeholder.com/300?text=OnePlus+13")
					.build());
			products.add(Product.builder()
					.name("Xiaomi 15 Ultra 512GB")
					.description("Xiaomi 15 Ultra mới nhất, chip Snapdragon 8 Gen 3, camera Leica 50MP + 50MP, pin 6000mAh.")
					.price(20000000.0)
					.category(androidCatId)
					.imageUrl("https://via.placeholder.com/300?text=Xiaomi+15+Ultra")
					.build());

			// iPhone
			String iphoneCatId = categoryMap.get("iPhone");
			products.add(Product.builder()
					.name("iPhone 16 Pro Max 256GB")
					.description("iPhone flagship mới nhất, chip A18 Pro, camera 48MP+12MP, màn hình Super Retina XDR 6.9\".")
					.price(35000000.0)
					.category(iphoneCatId)
					.imageUrl("https://via.placeholder.com/300?text=iPhone+16+Pro+Max")
					.build());
			products.add(Product.builder()
					.name("iPhone 16 Pro 512GB")
					.description("iPhone 16 Pro với chip A18 Pro, camera 48MP, Action button, titanium design, màn hình 6.1\".")
					.price(28000000.0)
					.category(iphoneCatId)
					.imageUrl("https://via.placeholder.com/300?text=iPhone+16+Pro")
					.build());
			products.add(Product.builder()
					.name("iPhone 16 128GB Midnight")
					.description("iPhone 16 chuẩn với chip A18, camera kép 12MP, pin bền cả ngày, iOS 18 mới.")
					.price(22000000.0)
					.category(iphoneCatId)
					.imageUrl("https://via.placeholder.com/300?text=iPhone+16")
					.build());
			products.add(Product.builder()
					.name("iPhone 15 Pro Max 256GB")
					.description("iPhone 15 Pro Max gen trước, chip A17 Pro, titanium design, camera 48MP, giá rẻ hơn.")
					.price(30000000.0)
					.category(iphoneCatId)
					.imageUrl("https://via.placeholder.com/300?text=iPhone+15+Pro+Max")
					.build());
			products.add(Product.builder()
					.name("iPhone 15 128GB Blue")
					.description("iPhone 15 chuẩn giá tốt, chip A16, camera kép, USB-C, pin tốt.")
					.price(18000000.0)
					.category(iphoneCatId)
					.imageUrl("https://via.placeholder.com/300?text=iPhone+15")
					.build());

			// RAM
			String ramCatId = categoryMap.get("RAM");
			products.add(Product.builder()
					.name("Kingston Fury Beast DDR5 32GB (2x16GB) 6000MHz")
					.description("RAM DDR5 cao cấp Kingston Fury, tốc độ 6000MHz, RGB lighting, tản nhiệt tuto tốt. GIÁ CAO!")
					.price(3500000.0)
					.category(ramCatId)
					.imageUrl("https://via.placeholder.com/300?text=Kingston+Fury+DDR5")
					.build());
			products.add(Product.builder()
					.name("G.Skill Trident Z5 RGB DDR5 64GB Kit (2x32GB)")
					.description("G.Skill Trident Z5, DDR5 6000MHz, 64GB kit, CAS Latency 30, lighting RGB")
					.price(5800000.0)
					.category(ramCatId)
					.imageUrl("https://via.placeholder.com/300?text=G.Skill+Trident+Z5")
					.build());
			products.add(Product.builder()
					.name("Corsair Dominator Platinum RGB DDR5 32GB")
					.description("Corsair Dominator cao cấp, DDR5 6000MHz, 32GB, RGB Lighting, tản nhiệt tốt.")
					.price(4200000.0)
					.category(ramCatId)
					.imageUrl("https://via.placeholder.com/300?text=Corsair+Dominator")
					.build());
			products.add(Product.builder()
					.name("Crucial Ballistix DDR4 32GB (2x16GB) 3600MHz")
					.description("Crucial Ballistix DDR4, tốc độ 3600MHz, 32GB kit, không RGB, giá rẻ hơn DDR5.")
					.price(2800000.0)
					.category(ramCatId)
					.imageUrl("https://via.placeholder.com/300?text=Crucial+Ballistix")
					.build());
			products.add(Product.builder()
					.name("ADATA XPG Spectrix D50 32GB DDR5 6000MHz")
					.description("ADATA XPG Spectrix DDR5, 32GB, 6000MHz, RGB quads lighting, hiệu năng cao.")
					.price(3200000.0)
					.category(ramCatId)
					.imageUrl("https://via.placeholder.com/300?text=ADATA+XPG")
					.build());

			// SSD
			String ssdCatId = categoryMap.get("SSD");
			products.add(Product.builder()
					.name("Samsung 990 Pro NVMe M.2 2TB")
					.description("Samsung 990 Pro PCIe 4.0 NVMe, 2TB, tốc độ 7100MB/s, phù hợp chơi game, rendering.")
					.price(4500000.0)
					.category(ssdCatId)
					.imageUrl("https://via.placeholder.com/300?text=Samsung+990+Pro")
					.build());
			products.add(Product.builder()
					.name("WD Black SN850X 2TB")
					.description("Western Digital WD Black SN850X, PCIe 4.0, 2TB, 7000MB/s, nhiều người chọn.")
					.price(3800000.0)
					.category(ssdCatId)
					.imageUrl("https://via.placeholder.com/300?text=WD+Black+SN850X")
					.build());
			products.add(Product.builder()
					.name("Crucial P5 Plus 2TB")
					.description("Crucial P5 Plus PCIe 4.0, 2TB, 6600MB/s, giá tốt hơn, chất lượng đảm bảo.")
					.price(2900000.0)
					.category(ssdCatId)
					.imageUrl("https://via.placeholder.com/300?text=Crucial+P5+Plus")
					.build());
			products.add(Product.builder()
					.name("Kingston NV2 2TB")
					.description("Kingston NV2 PCIe 4.0, 2TB, 3500MB/s, giá rẻ, phù hợp entry-level.")
					.price(2400000.0)
					.category(ssdCatId)
					.imageUrl("https://via.placeholder.com/300?text=Kingston+NV2")
					.build());
			products.add(Product.builder()
					.name("Sabrent Rocket 4 Plus 2TB")
					.description("Sabrent Rocket 4 Plus PCIe 4.0, 2TB, 7000MB/s, giá cạnh tranh, hiệu năng tốt.")
					.price(3200000.0)
					.category(ssdCatId)
					.imageUrl("https://via.placeholder.com/300?text=Sabrent+Rocket")
					.build());

			// Mainboard
			String mainboardCatId = categoryMap.get("Mainboard");
			products.add(Product.builder()
					.name("ASUS ROG STRIX Z790-E Gaming WiFi")
					.description("Mainboard flagship ASUS ROG, socket LGA1700, hỗ trợ DDR5, PCIe 5.0, WiFi 6E.")
					.price(8500000.0)
					.category(mainboardCatId)
					.imageUrl("https://via.placeholder.com/300?text=ASUS+ROG+Z790-E")
					.build());
			products.add(Product.builder()
					.name("MSI MEG Z790 ACE")
					.description("Mainboard cao cấp MSI, socket LGA1700, DDR5, PCIe 5.0, âm thanh Nahimic tốt.")
					.price(9200000.0)
					.category(mainboardCatId)
					.imageUrl("https://via.placeholder.com/300?text=MSI+MEG+Z790")
					.build());
			products.add(Product.builder()
					.name("Gigabyte Z790 AORUS Master")
					.description("Mainboard Gigabyte mạnh, socket LGA1700, DDR5 support, chíp LAN Intel 2.5GB.")
					.price(7800000.0)
					.category(mainboardCatId)
					.imageUrl("https://via.placeholder.com/300?text=Gigabyte+Z790")
					.build());
			products.add(Product.builder()
					.name("ASRock Z790 Phantom Gaming DPF")
					.description("Mainboard ASRock tuổi tác, socket LGA1700, DDR5, tính năng gaming tốt, giá hợp lý.")
					.price(6500000.0)
					.category(mainboardCatId)
					.imageUrl("https://via.placeholder.com/300?text=ASRock+Z790")
					.build());
			products.add(Product.builder()
					.name("ASUS ProArt Z790-CREATOR WiFi")
					.description("Mainboard dành cho creator, socket LGA1700, Thunderbolt 4, DDR5, PCIe 5.0.")
					.price(8000000.0)
					.category(mainboardCatId)
					.imageUrl("https://via.placeholder.com/300?text=ASUS+ProArt+Z790")
					.build());

			// HeadPhone
			String headphoneCatId = categoryMap.get("HeadPhone");
			products.add(Product.builder()
					.name("Sony WH-1000XM5 Wireless Headphones")
					.description("Tai nghe cao cấp Sony, noise canceling hàng đầu, pin 30 giờ, âm thanh HD LDAC.")
					.price(8500000.0)
					.category(headphoneCatId)
					.imageUrl("https://via.placeholder.com/300?text=Sony+WH-1000XM5")
					.build());
			products.add(Product.builder()
					.name("Bose QuietComfort Ultra Headphones")
					.description("Bose flagship, noise canceling tốt, âm thanh chất, thoải mái đeo lâu.")
					.price(9200000.0)
					.category(headphoneCatId)
					.imageUrl("https://via.placeholder.com/300?text=Bose+QC+Ultra")
					.build());
			products.add(Product.builder()
					.name("Apple AirPods Max Space Grey")
					.description("Apple AirPods Max mới! Thiết kế lạ lùng, Spatial Audio hay, âm thanh hay.")
					.price(12000000.0)
					.category(headphoneCatId)
					.imageUrl("https://via.placeholder.com/300?text=Apple+AirPods+Max")
					.build());
			products.add(Product.builder()
					.name("Sennheiser Momentum 4 Wireless")
					.description("Sennheiser cao cấp, pin 60 giờ(!), thiết kế đẹp, âm thanh cân bằng.")
					.price(5200000.0)
					.category(headphoneCatId)
					.imageUrl("https://via.placeholder.com/300?text=Sennheiser+Momentum+4")
					.build());
			products.add(Product.builder()
					.name("JBL Tour One M2 Wireless Headphones")
					.description("JBL flagship, noise canceling, Ambient Aware, pin 50 giờ, giá phải chăng.")
					.price(6800000.0)
					.category(headphoneCatId)
					.imageUrl("https://via.placeholder.com/300?text=JBL+Tour+One+M2")
					.build());

			// EarBud (Tai nghe true wireless)
			String earbudCatId = categoryMap.get("EarBud");
			products.add(Product.builder()
					.name("Apple AirPods Pro 2")
					.description("AirPods Pro mới nhất gen 2, noise canceling tốt, Adaptive Audio, Conversation Awareness.")
					.price(6400000.0)
					.category(earbudCatId)
					.imageUrl("https://via.placeholder.com/300?text=AirPods+Pro+2")
					.build());
			products.add(Product.builder()
					.name("Sony WF-1000XM5 TWS Earbuds")
					.description("Sony flagship TWS, noise canceling xuất sắc, âm thanh LDAC, pin 8 giờ/bộ.")
					.price(5800000.0)
					.category(earbudCatId)
					.imageUrl("https://via.placeholder.com/300?text=Sony+WF-1000XM5")
					.build());
			products.add(Product.builder()
					.name("Samsung Galaxy Buds3 Pro")
					.description("Galaxy Buds3 Pro, noise canceling, âm thanh mạnh, tích hợp tốt với Samsung.")
					.price(4200000.0)
					.category(earbudCatId)
					.imageUrl("https://via.placeholder.com/300?text=Galaxy+Buds3+Pro")
					.build());
			products.add(Product.builder()
					.name("Sennheiser Momentum True Wireless 4")
					.description("Sennheiser TWS mạnh, noise canceling tốt, pin 8 giờ, giá cạnh tranh.")
					.price(5500000.0)
					.category(earbudCatId)
					.imageUrl("https://via.placeholder.com/300?text=Sennheiser+Momentum+TW4")
					.build());
			products.add(Product.builder()
					.name("Jabra Elite 10 Earbuds")
					.description("Jabra Elite 10, noise canceling, pin tốt, microphone rõ ràng cho call.")
					.price(3800000.0)
					.category(earbudCatId)
					.imageUrl("https://via.placeholder.com/300?text=Jabra+Elite+10")
					.build());

			// Speaker
			String speakerCatId = categoryMap.get("Speaker");
			products.add(Product.builder()
					.name("JBL PartyBox 1000 Portable Speaker")
					.description("Loa JBL khủng, công suất 1100W, bass gây chấn động, LED ánh sáng, hỗ trợ DJ.")
					.price(28000000.0)
					.category(speakerCatId)
					.imageUrl("https://via.placeholder.com/300?text=JBL+PartyBox+1000")
					.build());
			products.add(Product.builder()
					.name("Sony ULT Field 7 Portable Speaker")
					.description("Sony ULT Field 7, loa di động mạnh, bass cuồng nhiệt, pin 12 tiếng, chống nước.")
					.price(12000000.0)
					.category(speakerCatId)
					.imageUrl("https://via.placeholder.com/300?text=Sony+ULT+Field+7")
					.build());
			products.add(Product.builder()
					.name("Marshall Stanmore III Speaker")
					.description("Marshall Stanmore với âm thanh retro-modern, công suất 80W, Bluetooth 5.1.")
					.price(8500000.0)
					.category(speakerCatId)
					.imageUrl("https://via.placeholder.com/300?text=Marshall+Stanmore+III")
					.build());
			products.add(Product.builder()
					.name("Bose SoundLink Max Portable Speaker")
					.description("Bose SoundLink Max, loa di động tuyệt vời, pin 24 giờ, chống nước IP67.")
					.price(6800000.0)
					.category(speakerCatId)
					.imageUrl("https://via.placeholder.com/300?text=Bose+SoundLink+Max")
					.build());
			products.add(Product.builder()
					.name("Ultimate Ears Boom 3 Speaker")
					.description("UE Boom 3 nhỏ gọn chứ hay, pin 15 giờ, chống nước IPX7, giá hợp lý.")
					.price(4200000.0)
					.category(speakerCatId)
					.imageUrl("https://via.placeholder.com/300?text=UE+Boom+3")
					.build());

			// Gaming
			String gamingCatId = categoryMap.get("Gaming");
			products.add(Product.builder()
					.name("Logitech G Pro X 60 Mechanical Keyboard")
					.description("Bàn phím gaming cao cấp Logitech, key swap nhanh, Lightspeed wireless, RGB.")
					.price(3200000.0)
					.category(gamingCatId)
					.imageUrl("https://via.placeholder.com/300?text=Logitech+G+Pro+X+60")
					.build());
			products.add(Product.builder()
					.name("Corsair M65 RGB Ultra Wireless Mouse")
					.description("Chuột gaming Corsair, 26000 DPI, 8 button, sạc nhanh, hiệu suất tối ưu.")
					.price(2800000.0)
					.category(gamingCatId)
					.imageUrl("https://via.placeholder.com/300?text=Corsair+M65")
					.build());
			products.add(Product.builder()
					.name("ASUS ROG Strix Impact II Wireless Mouse")
					.description("Chuột gaming ASUS, nhẹ 69g, 16000 DPI, kết nối 2.4GHz, pin lâu.")
					.price(2400000.0)
					.category(gamingCatId)
					.imageUrl("https://via.placeholder.com/300?text=ASUS+ROG+Impact+II")
					.build());
			products.add(Product.builder()
					.name("SteelSeries QcK Hard Mousepad")
					.description("Mousepad chuyên nghiệp SteelSeries, bề mặt hard, tốc độ tối ưu, bền.")
					.price(1200000.0)
					.category(gamingCatId)
					.imageUrl("https://via.placeholder.com/300?text=SteelSeries+QcK")
					.build());
			products.add(Product.builder()
					.name("Razer DeathAdder V3 Gaming Mouse")
					.description("Chuột Razer cao cấp, siêu nhẹ 63g, Focus Pro sensor, câu kết nối 2.4GHz.")
					.price(2200000.0)
					.category(gamingCatId)
					.imageUrl("https://via.placeholder.com/300?text=Razer+DeathAdder+V3")
					.build());

			// Console
			String consoleCatId = categoryMap.get("Console");
			products.add(Product.builder()
					.name("PlayStation 5 Pro 2TB")
					.description("PS5 Pro mới nhất, GPU cải tiến 67%, CPU boost, 2TB SSD, chơi 4K 120fps.")
					.price(16000000.0)
					.category(consoleCatId)
					.imageUrl("https://via.placeholder.com/300?text=PlayStation+5+Pro")
					.build());
			products.add(Product.builder()
					.name("Xbox Series X 1TB")
					.description("Xbox Series X, SSD 1TB siêu nhanh, 4K 120fps, Game Pass Ultimate hay.")
					.price(12000000.0)
					.category(consoleCatId)
					.imageUrl("https://via.placeholder.com/300?text=Xbox+Series+X")
					.build());
			products.add(Product.builder()
					.name("Nintendo Switch OLED Model 64GB")
					.description("Switch OLED mới nhất, màn hình OLED 7\", pin 9 giờ, hỗ trợ dock LAN.")
					.price(10000000.0)
					.category(consoleCatId)
					.imageUrl("https://via.placeholder.com/300?text=Nintendo+Switch+OLED")
					.build());
			products.add(Product.builder()
					.name("PlayStation 5 Slim 1TB")
					.description("PS5 Slim mới, kích thước nhỏ hơn, 1TB SSD, giá phải chăng hơn Pro.")
					.price(12500000.0)
					.category(consoleCatId)
					.imageUrl("https://via.placeholder.com/300?text=PlayStation+5+Slim")
					.build());
			products.add(Product.builder()
					.name("Xbox Series S 512GB")
					.description("Xbox Series S nhỏ gọn, 512GB, giá entry-level nhất, chơi game rất đáng.")
					.price(7500000.0)
					.category(consoleCatId)
					.imageUrl("https://via.placeholder.com/300?text=Xbox+Series+S")
					.build());

			// Handhelds (Cầm tay)
			String handheldsCatId = categoryMap.get("Handhelds");
			products.add(Product.builder()
					.name("Steam Deck OLED 1TB")
					.description("Steam Deck OLED mới nhất, màn hình OLED 7.4\", pin 8 giờ, 1TB SSD.")
					.price(14000000.0)
					.category(handheldsCatId)
					.imageUrl("https://via.placeholder.com/300?text=Steam+Deck+OLED+1TB")
					.build());
			products.add(Product.builder()
					.name("ROG Ally Z1 Extreme 512GB")
					.description("ASUS ROG Ally flagship, Z1 Extreme CPU, 512GB SSD, chơi game AAA mượt.")
					.price(12000000.0)
					.category(handheldsCatId)
					.imageUrl("https://via.placeholder.com/300?text=ROG+Ally+Z1+Extreme")
					.build());
			products.add(Product.builder()
					.name("Nintendo Switch Lite Turquoise")
					.description("Switch Lite nhỏ gọn, 5.5\" LCD, pin 5-7 giờ, dành chơi game Nintendo.")
					.price(6500000.0)
					.category(handheldsCatId)
					.imageUrl("https://via.placeholder.com/300?text=Switch+Lite")
					.build());
			products.add(Product.builder()
					.name("OnePlus Pad 11.61\" 128GB")
					.description("OnePlus Pad mạnh với chip Snapdragon, 11.61\" màn hình 144Hz, pin 13300mAh.")
					.price(8500000.0)
					.category(handheldsCatId)
					.imageUrl("https://via.placeholder.com/300?text=OnePlus+Pad")
					.build());
			products.add(Product.builder()
					.name("Apple iPad mini 7 64GB")
					.description("iPad mini gen 7, A17 Pro chip, 8.3\" màn hình Sharp, tốt cho sáng tạo.")
					.price(11000000.0)
					.category(handheldsCatId)
					.imageUrl("https://via.placeholder.com/300?text=iPad+mini+7")
					.build());

		productRepository.saveAll(products);
	}
}
