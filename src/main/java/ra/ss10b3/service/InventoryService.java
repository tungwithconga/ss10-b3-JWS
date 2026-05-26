package ra.ss10b3.service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.ss10b3.entity.Product;
import ra.ss10b3.entity.WarehouseKeeper;
import ra.ss10b3.repository.ProductRepository;
import ra.ss10b3.repository.WarehouseKeeperRepository;

import java.util.List;

@Slf4j
@Service
public class InventoryService {

    private final ProductRepository productRepo;
    private final WarehouseKeeperRepository keeperRepo;

    public InventoryService(ProductRepository productRepo, WarehouseKeeperRepository keeperRepo) {
        this.productRepo = productRepo;
        this.keeperRepo = keeperRepo;
    }

    @Transactional
    public void importProduct(String sku, Long quantity, Long keeperId) {
        WarehouseKeeper keeper = keeperRepo.findById(keeperId).orElseThrow();
        Product product = productRepo.findBySku(sku);
        if (product == null) throw new IllegalArgumentException("Không tìm thấy SKU!");
        product.setQuantity(product.getQuantity() + quantity);
        productRepo.save(product);
        log.info("Nhập kho thành công bởi keeper {} cho SKU {}", keeper.getStaffCode(), sku);
    }

    @Transactional
    public void exportProduct(String sku, Long quantity, Long keeperId) {
        WarehouseKeeper keeper = keeperRepo.findById(keeperId).orElseThrow();
        Product product = productRepo.findBySku(sku);
        if (product == null) throw new IllegalArgumentException("Không tìm thấy SKU!");
        if (product.getQuantity() < quantity) {
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }
        productRepo.exportProduct(sku, quantity);
        log.info("Xuất kho thành công bởi keeper {} cho SKU {}", keeper.getStaffCode(), sku);
    }

    public List<Product> lowStock() {
        return productRepo.findAll().stream().filter(p -> p.getQuantity() < 5).toList();
    }
}
