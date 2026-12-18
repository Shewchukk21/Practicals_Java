import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Lombok: @Data генерує геттери, сеттери, equals/hashCode;
// @AllArgsConstructor і @NoArgsConstructor — конструктори.
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    private int id;       // Унікальний ідентифікатор категорії
    private String name;  // Назва категорії

    // Власний toString (українською) замість згенерованого Lombok
    @Override
    public String toString() {
        return "Категорія{" +
                "id=" + id +
                ", назва='" + name + '\'' +
                '}';
    }
}
