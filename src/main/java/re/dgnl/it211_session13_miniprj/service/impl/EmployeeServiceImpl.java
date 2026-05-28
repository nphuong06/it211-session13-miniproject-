package re.dgnl.it211_session13_miniprj.service.impl;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import re.dgnl.it211_session13_miniprj.exception.ResourceNotFoundException;
import re.dgnl.it211_session13_miniprj.model.dto.EmployeeDTO;
import re.dgnl.it211_session13_miniprj.model.entity.Employee;
import re.dgnl.it211_session13_miniprj.repository.EmployeeRepository;
import re.dgnl.it211_session13_miniprj.service.EmployeeService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        logger.info("Đang lấy danh sách tất cả nhân viên");
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDTO getEmployeeById(Long id) {
        logger.info("Đang tìm nhân viên có ID: {}", id);
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Không tìm thấy nhân viên với ID: {}", id);
                    return new ResourceNotFoundException("Employee not found with id: " + id);
                });
        return convertToDTO(employee);
    }

    @Override
    public EmployeeDTO addEmployee(EmployeeDTO employeeDTO) {
        logger.info("Đang thêm nhân viên mới: {}", employeeDTO.getFullName());
        try {
            Employee employee = convertToEntity(employeeDTO);
            Employee savedEmployee = employeeRepository.save(employee);
            EmployeeDTO savedDTO = convertToDTO(savedEmployee);
            logger.info("Thêm nhân viên thành công với ID: {}", savedDTO.getId());
            return savedDTO;
        } catch (Exception e) {
            logger.error("Lỗi khi thêm nhân viên: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {
        logger.info("Đang cập nhật nhân viên ID: {}", id);
        try {
            // Kiểm tra tồn tại trước khi cập nhật
            employeeRepository.findById(id)
                    .orElseThrow(() -> {
                        logger.warn("Không tìm thấy nhân viên để cập nhật, ID: {}", id);
                        return new ResourceNotFoundException("Employee not found with id: " + id);
                    });

            Employee employee = convertToEntity(employeeDTO);
            employee.setId(id);  // Đảm bảo ID đúng
            Employee updatedEmployee = employeeRepository.save(employee);
            return convertToDTO(updatedEmployee);
        } catch (Exception e) {
            logger.error("Lỗi khi cập nhật nhân viên ID {}: {}", id, e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public void deleteEmployee(Long id) {
        logger.info("Đang xóa nhân viên ID: {}", id);
        try {
            employeeRepository.deleteById(id);
            logger.info("Xóa nhân viên ID: {} thành công", id);
        } catch (ResourceNotFoundException e) {
            logger.warn("Không tìm thấy nhân viên để xóa, ID: {}", id);
            throw e;
        } catch (Exception e) {
            logger.error("Lỗi khi xóa nhân viên ID {}: {}", id, e.getMessage(), e);
            throw e;
        }
    }

    private EmployeeDTO convertToDTO(Employee employee) {
        if (employee == null) return null;
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setFullName(employee.getFullName());
        dto.setDepartment(employee.getDepartment());
        dto.setSalary(employee.getSalary());
        return dto;
    }

    private Employee convertToEntity(EmployeeDTO dto) {
        if (dto == null) return null;
        Employee employee = new Employee();
        employee.setId(dto.getId());
        employee.setFullName(dto.getFullName());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());
        return employee;
    }
}