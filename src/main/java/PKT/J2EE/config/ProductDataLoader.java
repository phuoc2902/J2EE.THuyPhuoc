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
                .imageUrl("https://cdn2.fptshop.com.vn/unsafe/564x0/filters:quality(80)/Uploads/images/2015/Tin-Tuc/02/24/Macbook-pro-14-2023-m3-8cpu-10pu-1.jpg")
                .build());
        products.add(Product.builder()
                .name("Laptop ASUS ROG Zephyrus G16 RTX 4090")
                .description("Gaming laptop cao cấp với RTX 4090, Intel Core i9, 32GB RAM, màn hình 240Hz. Thiết kế mỏng nhẹ.")
                .price(28000000.0)
                .category(laptopCatId)
                .imageUrl("https://ttcenter.com.vn/uploads/product/mjbshlw6-1348-asus-rog-zephyrus-g16-2024-gu605mi-qr116w-intel-core-ultra-9-185h-16gb-1tb-geforce-rtx-4070-8gb-16-2-5k-oled-240hz-new.jpg")
                .build());
        products.add(Product.builder()
                .name("Laptop Dell XPS 15 i7 RTX 4070")
                .description("Laptop đa năng với Intel i7 gen 13, RTX 4070, 16GB RAM, màn hình 4K OLED 15.6 inch.")
                .price(25000000.0)
                .category(laptopCatId)
                .imageUrl("https://i.dell.com/is/image/DellContent/content/dam/ss2/product-images/dell-client-products/notebooks/xps-notebooks/xps-15-9530/media-gallery/laptop-xps-15-9530-t-silver-gallery-1.psd")
                .build());
        products.add(Product.builder()
                .name("Laptop Lenovo ThinkPad X1 Carbon Gen 11")
                .description("Laptop doanh nhân với Intel Core i7, 16GB RAM, SSD 512GB. Bàn phím tốt, pin bền 15 giờ.")
                .price(22000000.0)
                .category(laptopCatId)
                .imageUrl("https://p1-ofp.static.pub/medias/bWF0dGVyLzYyRDVCMzM1LUEwRjctNDU3OC04MTlCLThEMUVDMTYwNjM4Ng/lenovo-thinkpad-x1-carbon-gen-11-14-intel-01.png")
                .build());
        products.add(Product.builder()
                .name("Laptop HP Envy 15 Ryzen 7 RTX 4050")
                .description("Laptop mỏng với AMD Ryzen 7, RTX 4050, 16GB RAM, màn hình 2.5K 120Hz.")
                .price(20000000.0)
                .category(laptopCatId)
                .imageUrl("https://www.hp.com/us-en/shop/app/assets/images/product/77X87AV_1/center_facing.png")
                .build());

        // Desktop
        String desktopCatId = categoryMap.get("Desktop");
        products.add(Product.builder()
                .name("PC Gaming RTX 4090 i9 13900KS")
                .description("Gaming PC cao cấp với i9 13900KS, RTX 4090, 64GB RAM, 2TB SSD NVMe. Hiệu năng vô địch.")
                .price(35000000.0)
                .category(desktopCatId)
                .imageUrl("https://rog.asus.com/media/1665451421715.jpg")
                .build());
        products.add(Product.builder()
                .name("Workstation Dell Precision 5680")
                .description("Workstation chuyên nghiệp với Intel Xeon W, RTX 5880 Ada, 128GB RAM. Dành cho 3D rendering, video.")
                .price(30000000.0)
                .category(desktopCatId)
                .imageUrl("https://i.dell.com/is/image/DellContent/content/dam/ss2/product-images/dell-client-products/notebooks/precision-notebooks/precision-5680/media-gallery/mws-5680-nt-gray-gallery-1.psd")
                .build());
        products.add(Product.builder()
                .name("iMac 24 inch M3 2024")
                .description("Apple iMac 24 inch với chip M3, 8GB RAM, 256GB SSD. Thiết kế đẹp, màn hình Retina xịn.")
                .price(28000000.0)
                .category(desktopCatId)
                .imageUrl("https://www.apple.com/v/imac/p/images/overview/color_front_blue__eb8ps8o7u3ue_large.jpg")
                .build());
        products.add(Product.builder()
                .name("PC ASUS Gaming ProArt RTX 4080")
                .description("Desktop chuyên dụng ASUS với RTX 4080, i7 13700K, 32GB RAM, 1TB SSD.")
                .price(25000000.0)
                .category(desktopCatId)
                .imageUrl("https://dlcdnwebbots.asus.com/gain/43E08770-4B1D-4952-B833-F1B057C0C7F9/")
                .build());
        products.add(Product.builder()
                .name("Lenovo Legion Tower RTX 4070 Ti")
                .description("Gaming PC với AMD Ryzen 7 5800X3D, RTX 4070 Ti, 32GB RAM. Giá tốt cho hiệu năng.")
                .price(18000000.0)
                .category(desktopCatId)
                .imageUrl("https://p4-ofp.static.pub/fes/cms/2023/01/20/m5z28itk1j42398z6u6v3s8z8j1r6m144214.png")
                .build());

        // Android Phone
        String androidCatId = categoryMap.get("Android");
        products.add(Product.builder()
                .name("Samsung Galaxy S24 Ultra 512GB")
                .description("Flagship Samsung mới nhất với chip Snapdragon 8 Gen 3, camera 200MP, màn hình 6.8\" 120Hz.")
                .price(25000000.0)
                .category(androidCatId)
                .imageUrl("https://images.samsung.com/is/image/samsung/p6pim/vn/2401/gallery/vn-galaxy-s24-s928-sm-s928bztqvnv-thumb-539305949")
                .build());
        products.add(Product.builder()
                .name("Samsung Galaxy Z Fold 6 512GB")
                .description("Flagship gập Samsung với chip Snapdragon 8 Gen 3, 2 màn hình AMOLED 120Hz, hinge cải tiến.")
                .price(35000000.0)
                .category(androidCatId)
                .imageUrl("https://images.samsung.com/is/image/samsung/p6pim/vn/sm-f956fztaxlm/gallery/vn-galaxy-z-fold6-f956-sm-f956fztaxlm-thumb-542385382")
                .build());
        products.add(Product.builder()
                .name("Google Pixel 9 Pro XL 256GB")
                .description("Google Pixel 9 Pro XL mới nhất, chip Tensor G4, camera AI hay, màn hình 6.8\" LTPO.")
                .price(23000000.0)
                .category(androidCatId)
                .imageUrl("https://lh3.googleusercontent.com/fife/ALs6j_Eq1G_vR_6C-n8i7M1n_m7z7M") // Google Store Asset
                .build());
        products.add(Product.builder()
                .name("OnePlus 13 256GB Midnight Black")
                .description("OnePlus 13 với chip Snapdragon 8 Gen 3 Leading, 12GB RAM, 256GB storage, sạc 100W.")
                .price(18000000.0)
                .category(androidCatId)
                .imageUrl("https://image01.oneplus.net/ebp/202302/03/1355/437452e69837777174668853b006c747.png")
                .build());
        products.add(Product.builder()
                .name("Xiaomi 15 Ultra 512GB")
                .description("Xiaomi 15 Ultra mới nhất, chip Snapdragon 8 Gen 3, camera Leica 50MP + 50MP, pin 6000mAh.")
                .price(20000000.0)
                .category(androidCatId)
                .imageUrl("https://i01.appmifile.com/webfile/globalimg/products/pc/xiaomi-14-ultra/section01.jpg")
                .build());

        // iPhone
        String iphoneCatId = categoryMap.get("iPhone");
        products.add(Product.builder()
                .name("iPhone 16 Pro Max 256GB")
                .description("iPhone flagship mới nhất, chip A18 Pro, camera 48MP+12MP, màn hình Super Retina XDR 6.9\".")
                .price(35000000.0)
                .category(iphoneCatId)
                .imageUrl("https://www.apple.com/v/iphone-16-pro/a/images/overview/product-viewer/iphone-pro/finish_desert_titanium__er6227v8v36u_large.jpg")
                .build());
        products.add(Product.builder()
                .name("iPhone 16 Pro 512GB")
                .description("iPhone 16 Pro với chip A18 Pro, camera 48MP, Action button, titanium design, màn hình 6.1\".")
                .price(28000000.0)
                .category(iphoneCatId)
                .imageUrl("https://www.apple.com/v/iphone-16-pro/a/images/overview/copy-emails/finish_natural_titanium__fde65p7w656u_large.jpg")
                .build());
        products.add(Product.builder()
                .name("iPhone 16 128GB Midnight")
                .description("iPhone 16 chuẩn với chip A18, camera kép 12MP, pin bền cả ngày, iOS 18 mới.")
                .price(22000000.0)
                .category(iphoneCatId)
                .imageUrl("https://www.apple.com/v/iphone-16/a/images/overview/product-viewer/iphone-16/finish_black__6px9f56p5eeu_large.jpg")
                .build());
        products.add(Product.builder()
                .name("iPhone 15 Pro Max 256GB")
                .description("iPhone 15 Pro Max gen trước, chip A17 Pro, titanium design, camera 48MP, giá rẻ hơn.")
                .price(30000000.0)
                .category(iphoneCatId)
                .imageUrl("https://www.apple.com/newsroom/images/2023/09/apple-unveils-iphone-15-pro-and-iphone-15-pro-max/article/Apple-iPhone-15-Pro-lineup-color-lineup-230912_big.jpg.large.jpg")
                .build());
        products.add(Product.builder()
                .name("iPhone 15 128GB Blue")
                .description("iPhone 15 chuẩn giá tốt, chip A16, camera kép, USB-C, pin tốt.")
                .price(18000000.0)
                .category(iphoneCatId)
                .imageUrl("https://www.apple.com/v/iphone-15/apple-events/images/overview/blue_hero__f50yq9gq60qu_large.jpg")
                .build());

        // RAM
        String ramCatId = categoryMap.get("RAM");
        products.add(Product.builder()
                .name("Kingston Fury Beast DDR5 32GB (2x16GB) 6000MHz")
                .description("RAM DDR5 cao cấp Kingston Fury, tốc độ 6000MHz, RGB lighting, tản nhiệt tuto tốt. GIÁ CAO!")
                .price(3500000.0)
                .category(ramCatId)
                .imageUrl("https://www.kingston.com/images/memory/gaming/fury-beast-ddr5-1-lg.jpg")
                .build());
        products.add(Product.builder()
                .name("G.Skill Trident Z5 RGB DDR5 64GB Kit (2x32GB)")
                .description("G.Skill Trident Z5, DDR5 6000MHz, 64GB kit, CAS Latency 30, lighting RGB")
                .price(5800000.0)
                .category(ramCatId)
                .imageUrl("https://www.gskill.com/img/pr/TZ5RK_01.jpg")
                .build());
        products.add(Product.builder()
                .name("Corsair Dominator Platinum RGB DDR5 32GB")
                .description("Corsair Dominator cao cấp, DDR5 6000MHz, 32GB, RGB Lighting, tản nhiệt tốt.")
                .price(4200000.0)
                .category(ramCatId)
                .imageUrl("https://assets.corsair.com/image/upload/c_pad,q_auto,h_600,w_600/products/Memory/CMT32GX5M2B6000C36/Gallery/DOMINATOR_PLAT_DDR5_BLACK_01.webp")
                .build());
        products.add(Product.builder()
                .name("Crucial Ballistix DDR4 32GB (2x16GB) 3600MHz")
                .description("Crucial Ballistix DDR4, tốc độ 3600MHz, 32GB kit, không RGB, giá rẻ hơn DDR5.")
                .price(2800000.0)
                .category(ramCatId)
                .imageUrl("https://content.crucial.com/content/dam/crucial/dram-products/ballistix/images/product/crucial-ballistix-black-3d-rgb-product-image.psd.transform/main-image/image.png")
                .build());
        products.add(Product.builder()
                .name("ADATA XPG Spectrix D50 32GB DDR5 6000MHz")
                .description("ADATA XPG Spectrix DDR5, 32GB, 6000MHz, RGB quads lighting, hiệu năng cao.")
                .price(3200000.0)
                .category(ramCatId)
                .imageUrl("https://www.adata.com/upload/ProductGallery/productGallery8601.jpg")
                .build());

        // SSD
        String ssdCatId = categoryMap.get("SSD");
        products.add(Product.builder()
                .name("Samsung 990 Pro NVMe M.2 2TB")
                .description("Samsung 990 Pro PCIe 4.0 NVMe, 2TB, tốc độ 7100MB/s, phù hợp chơi game, rendering.")
                .price(4500000.0)
                .category(ssdCatId)
                .imageUrl("https://images.samsung.com/is/image/samsung/p6pim/vn/mz-v9p2t0bw/gallery/vn-990-pro-mz-v9p2t0bw-thumb-534164893")
                .build());
        products.add(Product.builder()
                .name("WD Black SN850X 2TB")
                .description("Western Digital WD Black SN850X, PCIe 4.0, 2TB, 7000MB/s, nhiều người chọn.")
                .price(3800000.0)
                .category(ssdCatId)
                .imageUrl("https://www.westerndigital.com/content/dam/store/en-us/assets/products/internal-storage/wd-black-sn850x-nvme-ssd/gallery/2tb/wd-black-sn850x-nvme-ssd-2tb-front.png")
                .build());
        products.add(Product.builder()
                .name("Crucial P5 Plus 2TB")
                .description("Crucial P5 Plus PCIe 4.0, 2TB, 6600MB/s, giá tốt hơn, chất lượng đảm bảo.")
                .price(2900000.0)
                .category(ssdCatId)
                .imageUrl("https://content.crucial.com/content/dam/crucial/ssd-products/p5-plus/images/product/crucial-p5-plus-ssd-product-image.psd.transform/main-image/image.png")
                .build());
        products.add(Product.builder()
                .name("Kingston NV2 2TB")
                .description("Kingston NV2 PCIe 4.0, 2TB, 3500MB/s, giá rẻ, phù hợp entry-level.")
                .price(2400000.0)
                .category(ssdCatId)
                .imageUrl("https://www.kingston.com/images/products/snv2s-front-lg.jpg")
                .build());
        products.add(Product.builder()
                .name("Sabrent Rocket 4 Plus 2TB")
                .description("Sabrent Rocket 4 Plus PCIe 4.0, 2TB, 7000MB/s, giá cạnh tranh, hiệu năng tốt.")
                .price(3200000.0)
                .category(ssdCatId)
                .imageUrl("https://www.sabrent.com/wp-content/uploads/2020/11/SB-RKT4P-2TB_01.jpg")
                .build());

        // Mainboard
        String mainboardCatId = categoryMap.get("Mainboard");
        products.add(Product.builder()
                .name("ASUS ROG STRIX Z790-E Gaming WiFi")
                .description("Mainboard flagship ASUS ROG, socket LGA1700, hỗ trợ DDR5, PCIe 5.0, WiFi 6E.")
                .price(8500000.0)
                .category(mainboardCatId)
                .imageUrl("https://rog.asus.com/motherboards/rog-strix/rog-strix-z790-e-gaming-wifi-model/gallery")
                .build());
        products.add(Product.builder()
                .name("MSI MEG Z790 ACE")
                .description("Mainboard cao cấp MSI, socket LGA1700, DDR5, PCIe 5.0, âm thanh Nahimic tốt.")
                .price(9200000.0)
                .category(mainboardCatId)
                .imageUrl("https://www.msi.com/Motherboard/MEG-Z790-ACE/Gallery")
                .build());
        products.add(Product.builder()
                .name("Gigabyte Z790 AORUS Master")
                .description("Mainboard Gigabyte mạnh, socket LGA1700, DDR5 support, chíp LAN Intel 2.5GB.")
                .price(7800000.0)
                .category(mainboardCatId)
                .imageUrl("https://static.gigabyte.com/StaticFile/Image/Global/e31244799052b6510360a0342337d6ec/Product/33139/png/1000")
                .build());
        products.add(Product.builder()
                .name("ASRock Z790 Phantom Gaming DPF")
                .description("Mainboard ASRock tuổi tác, socket LGA1700, DDR5, tính năng gaming tốt, giá hợp lý.")
                .price(6500000.0)
                .category(mainboardCatId)
                .imageUrl("https://pg.asrock.com/mb/Intel/Z790%20Phantom%20Gaming%20Nova%20WiFi/Gallery/L1.png")
                .build());
        products.add(Product.builder()
                .name("ASUS ProArt Z790-CREATOR WiFi")
                .description("Mainboard dành cho creator, socket LGA1700, Thunderbolt 4, DDR5, PCIe 5.0.")
                .price(8000000.0)
                .category(mainboardCatId)
                .imageUrl("https://dlcdnwebbots.asus.com/gain/3D215E1D-3A2F-4C23-8B3B-8C9B8662B7F9/")
                .build());

        // HeadPhone
        String headphoneCatId = categoryMap.get("HeadPhone");
        products.add(Product.builder()
                .name("Sony WH-1000XM5 Wireless Headphones")
                .description("Tai nghe cao cấp Sony, noise canceling hàng đầu, pin 30 giờ, âm thanh HD LDAC.")
                .price(8500000.0)
                .category(headphoneCatId)
                .imageUrl("https://www.sony.com.vn/image/61455588b3bc9a86b19409618f381671?fmt=pjpeg&bgcolor=FFFFFF&bgc=FFFFFF&wid=600&hei=600")
                .build());
        products.add(Product.builder()
                .name("Bose QuietComfort Ultra Headphones")
                .description("Bose flagship, noise canceling tốt, âm thanh chất, thoải mái đeo lâu.")
                .price(9200000.0)
                .category(headphoneCatId)
                .imageUrl("https://assets.bose.com/content/dam/Bose_DAM/Web/consumer_electronics/global/products/headphones/qc_ultra_headphones/product_silo_images/QC-Ultra-HP-Black-Front-View.psd")
                .build());
        products.add(Product.builder()
                .name("Apple AirPods Max Space Grey")
                .description("Apple AirPods Max mới! Thiết kế lạ lùng, Spatial Audio hay, âm thanh hay.")
                .price(12000000.0)
                .category(headphoneCatId)
                .imageUrl("https://www.apple.com/v/airpods-max/f/images/overview/design_colors_space_gray__f98889a7v6ie_large.jpg")
                .build());
        products.add(Product.builder()
                .name("Sennheiser Momentum 4 Wireless")
                .description("Sennheiser cao cấp, pin 60 giờ(!), thiết kế đẹp, âm thanh cân bằng.")
                .price(5200000.0)
                .category(headphoneCatId)
                .imageUrl("https://assets.sennheiser-hearing.com/img/26422/x1_desktop_M4_White_Product_Matrix_1.jpg")
                .build());
        products.add(Product.builder()
                .name("JBL Tour One M2 Wireless Headphones")
                .description("JBL flagship, noise canceling, Ambient Aware, pin 50 giờ, giá phải chăng.")
                .price(6800000.0)
                .category(headphoneCatId)
                .imageUrl("https://www.jbl.com.vn/dw/image/v2/AAJI_PRD/on/demandware.static/-/Sites-masterCatalog_Harman/default/dw8a4918e5/JBL_Tour_One_M2_Black_Hero.png")
                .build());

        // EarBud
        String earbudCatId = categoryMap.get("EarBud");
        products.add(Product.builder()
                .name("Apple AirPods Pro 2")
                .description("AirPods Pro mới nhất gen 2, noise canceling tốt, Adaptive Audio, Conversation Awareness.")
                .price(6400000.0)
                .category(earbudCatId)
                .imageUrl("https://www.apple.com/v/airpods-pro/h/images/overview/magsafe_case__bxo9m26wz68i_large.jpg")
                .build());
        products.add(Product.builder()
                .name("Sony WF-1000XM5 TWS Earbuds")
                .description("Sony flagship TWS, noise canceling xuất sắc, âm thanh LDAC, pin 8 giờ/bộ.")
                .price(5800000.0)
                .category(earbudCatId)
                .imageUrl("https://www.sony.com.vn/image/62b66a8775f053229b35a7090f70154e?fmt=pjpeg&bgcolor=FFFFFF&bgc=FFFFFF&wid=600&hei=600")
                .build());
        products.add(Product.builder()
                .name("Samsung Galaxy Buds3 Pro")
                .description("Galaxy Buds3 Pro, noise canceling, âm thanh mạnh, tích hợp tốt với Samsung.")
                .price(4200000.0)
                .category(earbudCatId)
                .imageUrl("https://images.samsung.com/is/image/samsung/p6pim/vn/2407/gallery/vn-galaxy-buds3-pro-r630-sm-r630nzaaxlm-thumb-542171246")
                .build());
        products.add(Product.builder()
                .name("Sennheiser Momentum True Wireless 4")
                .description("Sennheiser TWS mạnh, noise canceling tốt, pin 8 giờ, giá cạnh tranh.")
                .price(5500000.0)
                .category(earbudCatId)
                .imageUrl("https://assets.sennheiser-hearing.com/img/29285/x1_desktop_MTW4_Black_Copper_Product_Matrix_1.jpg")
                .build());
        products.add(Product.builder()
                .name("Jabra Elite 10 Earbuds")
                .description("Jabra Elite 10, noise canceling, pin tốt, microphone rõ ràng cho call.")
                .price(3800000.0)
                .category(earbudCatId)
                .imageUrl("https://www.jabra.com/-/media/Images/Products/Jabra-Elite-10/Product-Matrix/Elite-10-Matte-Black.png")
                .build());

        // Speaker
        String speakerCatId = categoryMap.get("Speaker");
        products.add(Product.builder()
                .name("JBL PartyBox 1000 Portable Speaker")
                .description("Loa JBL khủng, công suất 1100W, bass gây chấn động, LED ánh sáng, hỗ trợ DJ.")
                .price(28000000.0)
                .category(speakerCatId)
                .imageUrl("https://www.jbl.com.vn/dw/image/v2/AAJI_PRD/on/demandware.static/-/Sites-masterCatalog_Harman/default/dw3d67f794/JBL_PartyBox_1000_Hero.png")
                .build());
        products.add(Product.builder()
                .name("Sony ULT Field 7 Portable Speaker")
                .description("Sony ULT Field 7, loa di động mạnh, bass cuồng nhiệt, pin 12 tiếng, chống nước.")
                .price(12000000.0)
                .category(speakerCatId)
                .imageUrl("https://www.sony.com.vn/image/49340f177659424d5673d3283282f6f4?fmt=pjpeg&bgcolor=FFFFFF&bgc=FFFFFF&wid=600&hei=600")
                .build());
        products.add(Product.builder()
                .name("Marshall Stanmore III Speaker")
                .description("Marshall Stanmore với âm thanh retro-modern, công suất 80W, Bluetooth 5.1.")
                .price(8500000.0)
                .category(speakerCatId)
                .imageUrl("https://www.marshallheadphones.com/on/demandware.static/-/Sites-zs-master-catalog/default/dwed47926e/images/marshall/speakers/stanmore-iii/black/high-res/stanmore-iii-black-1.png")
                .build());
        products.add(Product.builder()
                .name("Bose SoundLink Max Portable Speaker")
                .description("Bose SoundLink Max, loa di động tuyệt vời, pin 24 giờ, chống nước IP67.")
                .price(6800000.0)
                .category(speakerCatId)
                .imageUrl("https://assets.bose.com/content/dam/Bose_DAM/Web/consumer_electronics/global/products/speakers/soundlink_max/product_silo_images/SL_Max_Blue_Hero_1200x1022.psd")
                .build());
        products.add(Product.builder()
                .name("Ultimate Ears Boom 3 Speaker")
                .description("UE Boom 3 nhỏ gọn chứ hay, pin 15 giờ, chống nước IPX7, giá hợp lý.")
                .price(4200000.0)
                .category(speakerCatId)
                .imageUrl("https://custom.ultimateears.com/products/boom-3/images/boom-3-hero.png")
                .build());

        // Gaming
        String gamingCatId = categoryMap.get("Gaming");
        products.add(Product.builder()
                .name("Logitech G Pro X 60 Mechanical Keyboard")
                .description("Bàn phím gaming cao cấp Logitech, key swap nhanh, Lightspeed wireless, RGB.")
                .price(3200000.0)
                .category(gamingCatId)
                .imageUrl("https://resource.logitechg.com/w_1000,c_limit,q_auto,f_auto,dpr_2.0/d_transparent.gif/content/dam/gaming/en/products/pro-x-60/gallery/pro-x-60-black-gallery-1.png")
                .build());
        products.add(Product.builder()
                .name("Corsair M65 RGB Ultra Wireless Mouse")
                .description("Chuột gaming Corsair, 26000 DPI, 8 button, sạc nhanh, hiệu suất tối ưu.")
                .price(2800000.0)
                .category(gamingCatId)
                .imageUrl("https://assets.corsair.com/image/upload/c_pad,q_auto,h_600,w_600/products/Gaming-Mice/CH-9319411-NA/Gallery/M65_RGB_ULTRA_WIRELESS_01.webp")
                .build());
        products.add(Product.builder()
                .name("ASUS ROG Strix Impact II Wireless Mouse")
                .description("Chuột gaming ASUS, nhẹ 69g, 16000 DPI, kết nối 2.4GHz, pin lâu.")
                .price(2400000.0)
                .category(gamingCatId)
                .imageUrl("https://dlcdnwebbots.asus.com/gain/1C6E8770-4B1D-4952-B833-F1B057C0C7F9/")
                .build());
        products.add(Product.builder()
                .name("SteelSeries QcK Hard Mousepad")
                .description("Mousepad chuyên nghiệp SteelSeries, bề mặt hard, tốc độ tối ưu, bền.")
                .price(1200000.0)
                .category(gamingCatId)
                .imageUrl("https://media.steelseriescdn.com/thumbs/catalog/items/63821/f2766029519c4d2994e4f8d9f104332a.png")
                .build());
        products.add(Product.builder()
                .name("Razer DeathAdder V3 Gaming Mouse")
                .description("Chuột Razer cao cấp, siêu nhẹ 63g, Focus Pro sensor, câu kết nối 2.4GHz.")
                .price(2200000.0)
                .category(gamingCatId)
                .imageUrl("https://assets2.razerzone.com/images/pnx.assets/d69e43685f4794e6361a3d906806f366/deathadder-v3-pro-black-gallery-1.jpg")
                .build());

        // Console
        String consoleCatId = categoryMap.get("Console");
        products.add(Product.builder()
                .name("PlayStation 5 Pro 2TB")
                .description("PS5 Pro mới nhất, GPU cải tiến 67%, CPU boost, 2TB SSD, chơi 4K 120fps.")
                .price(16000000.0)
                .category(consoleCatId)
                .imageUrl("https://blog.playstation.com/tachyon/2024/09/84857409234857.jpg")
                .build());
        products.add(Product.builder()
                .name("Xbox Series X 1TB")
                .description("Xbox Series X, SSD 1TB siêu nhanh, 4K 120fps, Game Pass Ultimate hay.")
                .price(12000000.0)
                .category(consoleCatId)
                .imageUrl("https://assets.xboxservices.com/assets/fb/d2/fbd2a344-9626-47b2-bc42-f8c67c519d3f.png")
                .build());
        products.add(Product.builder()
                .name("Nintendo Switch OLED Model 64GB")
                .description("Switch OLED mới nhất, màn hình OLED 7\", pin 9 giờ, hỗ trợ dock LAN.")
                .price(10000000.0)
                .category(consoleCatId)
                .imageUrl("https://assets.nintendo.com/image/upload/f_auto/q_auto/dpr_2.0/c_scale,w_400/ncom/en_US/switch/system/nintendo-switch-oled-model-white/gallery/image01")
                .build());
        products.add(Product.builder()
                .name("PlayStation 5 Slim 1TB")
                .description("PS5 Slim mới, kích thước nhỏ hơn, 1TB SSD, giá phải chăng hơn Pro.")
                .price(12500000.0)
                .category(consoleCatId)
                .imageUrl("https://gmedia.playstation.com/is/image/SIEMC/ps5-slim-disc-console-featured-hardware-image-block-01-en-05oct23")
                .build());
        products.add(Product.builder()
                .name("Xbox Series S 512GB")
                .description("Xbox Series S nhỏ gọn, 512GB, giá entry-level nhất, chơi game rất đáng.")
                .price(7500000.0)
                .category(consoleCatId)
                .imageUrl("https://assets.xboxservices.com/assets/f1/b1/f1b13d7f-2f7a-426c-8594-547e1329c91a.png")
                .build());

        // Handhelds
        String handheldsCatId = categoryMap.get("Handhelds");
        products.add(Product.builder()
                .name("Steam Deck OLED 1TB")
                .description("Steam Deck OLED mới nhất, màn hình OLED 7.4\", pin 8 giờ, 1TB SSD.")
                .price(14000000.0)
                .category(handheldsCatId)
                .imageUrl("https://cdn.cloudflare.steamstatic.com/steamdeck/images/oled/hero_hardware.png")
                .build());
        products.add(Product.builder()
                .name("ROG Ally Z1 Extreme 512GB")
                .description("ASUS ROG Ally flagship, Z1 Extreme CPU, 512GB SSD, chơi game AAA mượt.")
                .price(12000000.0)
                .category(handheldsCatId)
                .imageUrl("https://dlcdnwebbots.asus.com/gain/497F07A0-9A72-409B-8B41-26B28749B866/")
                .build());
        products.add(Product.builder()
                .name("Nintendo Switch Lite Turquoise")
                .description("Switch Lite nhỏ gọn, 5.5\" LCD, pin 5-7 giờ, dành chơi game Nintendo.")
                .price(6500000.0)
                .category(handheldsCatId)
                .imageUrl("https://assets.nintendo.com/image/upload/f_auto/q_auto/dpr_2.0/c_scale,w_400/ncom/en_US/switch/system/nintendo-switch-lite-turquoise/gallery/image01")
                .build());
        products.add(Product.builder()
                .name("OnePlus Pad 11.61\" 128GB")
                .description("OnePlus Pad mạnh với chip Snapdragon, 11.61\" màn hình 144Hz, pin 9510mAh.")
                .price(8500000.0)
                .category(handheldsCatId)
                .imageUrl("https://image01.oneplus.net/ebp/202302/03/1355/437452e69837777174668853b006c747.png")
                .build());
        products.add(Product.builder()
                .name("Apple iPad mini 7 64GB")
                .description("iPad mini gen 7, A17 Pro chip, 8.3\" màn hình Liquid Retina, tốt cho sáng tạo.")
                .price(11000000.0)
                .category(handheldsCatId)
                .imageUrl("https://www.apple.com/v/ipad-mini/q/images/overview/select/product_mini__cl9pzz1y678m_large.png")
                .build());

        productRepository.saveAll(products);
    }
}