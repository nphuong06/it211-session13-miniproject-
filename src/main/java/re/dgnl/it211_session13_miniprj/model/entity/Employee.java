package re.dgnl.it211_session13_miniprj.model.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    private Long id;

    @NotBlank(message = "Họ và tên không được để trống")
    private String fullName;

    @NotBlank(message = "Phòng ban không được để trống")
    private String department;

    @Positive(message = "Lương phải lớn hơn 0")
    private Double salary;
}