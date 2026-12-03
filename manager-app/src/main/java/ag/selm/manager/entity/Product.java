package ag.selm.manager.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public record Product(Integer id, String title, String details) {
}

//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class Product {
//
//    private Integer id;
//    private String title;
//    private String details;
//}
