package br.edu.ifrn.exercise_spring.controllers;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.RestController;

import br.edu.ifrn.exercise_spring.model.Product;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/api")
public class ProductController {
    private ArrayList<Product> products = new ArrayList<Product>();

    public ProductController(){
        products.add(new Product(1, "Teste 1", 10.5, 50));
        products.add(new Product(2, "Teste 2", 50.99, 100));
    }

    private Product findProductById(long Id){
        return products.stream()
            .filter(p -> p.getId() == Id)
            .findFirst()
            .orElse(null);
    }

    @GetMapping("products")
    public ResponseEntity<ArrayList<Product>> getProductsList() {
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(products);
    }

    @PostMapping("products")
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        products.add(product);
        
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(product);
    }
    
    @GetMapping("products/{id}")
    public ResponseEntity<Product> getProductDetails(@PathVariable long id) {
        if (id < 0)
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(null);

        if (products.isEmpty())
            return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body(null);

        var product = findProductById(id);

        if (product == null)
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(null);

        return ResponseEntity
            .status(HttpStatus.OK)
            .body(product);
    }
    
    @PutMapping("products/{id}")
    public ResponseEntity<Product> editProduct(@PathVariable long id, @RequestBody Product productBody) {
        var existingProduct = findProductById(id);

        if (existingProduct == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        existingProduct.setId(productBody.getId());
        existingProduct.setName(productBody.getName());
        existingProduct.setPrice(productBody.getPrice());
        existingProduct.setQuantity(productBody.getQuantity());

        return ResponseEntity
            .status(HttpStatus.OK)
            .body(existingProduct);
    }

    @DeleteMapping("products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable long id){
        var product = findProductById(id);

        if (product == null)
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Nenhum produto encontrado");

        products.remove(product);

        return ResponseEntity
            .status(HttpStatus.OK)
            .body("Produto " + product.getName() + " foi deletado com sucesso!");
    }

}
