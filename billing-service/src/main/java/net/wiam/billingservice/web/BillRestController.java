package net.wiam.billingservice.web;


import net.wiam.billingservice.entities.Bill;
import net.wiam.billingservice.feign.CustomerServiceRestClient;
import net.wiam.billingservice.feign.InventoryServiceRestClient;
import net.wiam.billingservice.model.Customer;
import net.wiam.billingservice.repository.BillRepository;
import net.wiam.billingservice.repository.ProductItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BillRestController {
    @Autowired
    private BillRepository billRepository;
    @Autowired
    private ProductItemRepository productItemRepository;
    @Autowired
    private CustomerServiceRestClient customerServiceRestClient;
    @Autowired
    private InventoryServiceRestClient inventoryServiceRestClient;
@GetMapping("/bills/{id}")
    public Bill getBillById(@PathVariable Long id){

Bill bill = billRepository.findById(id).get();
Customer customer =
        customerServiceRestClient.findtCustomerById(bill.getCustomerId());
bill.setCustomer(customer);
bill.getProductItems().forEach(pi -> {
        pi.setProduct(inventoryServiceRestClient.getProduct(pi.getProductId()));
});
return bill;
    }


}
