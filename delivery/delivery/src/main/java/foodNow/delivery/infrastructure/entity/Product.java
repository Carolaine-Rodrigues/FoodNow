package foodNow.delivery.infrastructure.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "tb_product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private String image;
    private BigDecimal price;
    @ManyToOne
    @JoinColumn(name = "restaurant_id")
    private Restaurant restaurant;
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductIngredientOption> ingredientOptions = new ArrayList<>();

    public Product(){}

    public Product(Long id, String name, String description,
                   String image, BigDecimal price, Restaurant restaurant,
                   List<ProductIngredientOption> ingredientOption) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.image = image;
        this.price = price;
        this.restaurant = restaurant;
        this.ingredientOptions = ingredientOption;
    }

    public void removeIngredientOption(ProductIngredientOption option){
        ingredientOptions.remove(option);
        option.setProduct(null);
    }
    public void addIngredientOption(ProductIngredientOption option){
        ingredientOptions.add(option);
        option.setProduct(this);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }
    public List<ProductIngredientOption> getIngredientOptions(){
        return ingredientOptions;
    }
    public void setIngredientOptions(List<ProductIngredientOption> ingredientOptions){
        this.ingredientOptions =ingredientOptions;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id) && Objects.equals(name, product.name) && Objects.equals(description, product.description) && Objects.equals(image, product.image) && Objects.equals(price, product.price) && Objects.equals(restaurant, product.restaurant);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, image, price, restaurant);
    }
}
