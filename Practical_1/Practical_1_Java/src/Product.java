import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Lombok: @Data генерує геттери, сеттери, equals/hashCode;
// @AllArgsConstructor — конструктор з усіма полями, @NoArgsConstructor — порожній.
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private int id;              // Унікальний ідентифікатор товару
    private String name;         // Назва товару
    private double price;        // Ціна товару
    private String description;  // Опис товару
    private Category category;   // Категорія товару

    // Метод для виведення інформації про товар
    @Override
    public String toString() {
        return "Товар{" +
                "id=" + id +
                ", назва='" + name + '\'' +
                ", ціна=" + price +
                ", опис='" + description + '\'' +
                ", категорія='" + (category != null ? category.getName() : "—") + '\'' +
                '}';
    }
}
