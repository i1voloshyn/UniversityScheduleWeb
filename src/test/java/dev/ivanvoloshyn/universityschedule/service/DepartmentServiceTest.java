package dev.ivanvoloshyn.universityschedule.service;

import dev.ivanvoloshyn.universityschedule.dto.DepartmentFormDto;
import dev.ivanvoloshyn.universityschedule.entity.Department;
import dev.ivanvoloshyn.universityschedule.mapper.DepartmentMapper;
import dev.ivanvoloshyn.universityschedule.repository.DepartmentRepository;
import dev.ivanvoloshyn.universityschedule.utils.DepartmentTestDataFactory;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

    @Mock
    private DepartmentRepository departmentRepository;
    @Mock
    private AuditLogService auditLogService;
    @Mock
    private DepartmentMapper departmentMapper;
    @InjectMocks
    private DepartmentService departmentService;
    private Department inputDepartment;

    @BeforeEach
    void setUp() {
        inputDepartment = DepartmentTestDataFactory.createDefaultDepartment();
        inputDepartment.setId(null);
    }

    @Test
    void createDepartment_ShouldReturnSavedDepartment() {
        Long id = 43L;
        DepartmentFormDto dto = DepartmentTestDataFactory.createRandomDepartmentFormDto();
        Department department = Department.builder()
                .departmentName(dto.departmentName())
                .departmentDescription(dto.departmentDescription())
                .build();
        department.setId(id);
        when(departmentMapper.toEntity(dto)).thenReturn(department);
        when(departmentRepository.save(any(Department.class))).thenReturn(department);
        departmentService.createDepartment(dto);

        verify(departmentMapper).toEntity(dto);
        verify(departmentRepository).save(department);
    }

    @Test
    void createDepartment_WhenRepositoryThrowsDataException_ShouldPropagateException() {

        DepartmentFormDto dto = DepartmentTestDataFactory.createRandomDepartmentFormDto();
        Department department = Department.builder()
                .departmentName(dto.departmentName())
                .departmentDescription(dto.departmentDescription())
                .build();

        when(departmentMapper.toEntity(dto)).thenReturn(department);

        when(departmentRepository.save(any(Department.class)))
                .thenThrow(new DataIntegrityViolationException("Constraint violation"));
        DataIntegrityViolationException ex = assertThrows(
                DataIntegrityViolationException.class,
                () -> departmentService.createDepartment(dto)
        );
        assertTrue(ex.getMessage().contains("Constraint violation"));
        verify(departmentRepository).save(any(Department.class));
        verifyNoMoreInteractions(departmentRepository);
    }

    @Test
    void updateDepartment_WhenFound_ShouldReturnUpdatedDepartment() {
        Long id = 5L;
        Department existing = Department.builder()
                .id(id)
                .departmentName("OldName")
                .departmentDescription("OldDesc")
                .build();
        Department updatedData = Department.builder()
                .departmentName("NewName")
                .departmentDescription("NewDesc")
                .build();
        when(departmentRepository.findById(id)).thenReturn(Optional.of(existing));
        departmentService.updateDepartment(id, updatedData);

        verify(departmentRepository).findById(id);
        verifyNoMoreInteractions(departmentRepository);

    }

    @Test
    void updateDepartment_WhenNotFound_ShouldThrowEntityNotFoundException() {
        Long id = 8L;
        when(departmentRepository.findById(id)).thenReturn(Optional.empty());
        EntityNotFoundException ex = assertThrows(
                EntityNotFoundException.class,
                () -> departmentService.updateDepartment(id, inputDepartment)
        );
        assertTrue(ex.getMessage().contains("Department with ID " + id + " not found"));
        verify(departmentRepository).findById(id);
        verifyNoMoreInteractions(departmentRepository);
    }

    @Test
    void deleteDepartment_ShouldDeleteDepartment() {
        Long id = 10L;
        departmentService.deleteDepartment(id);
        verify(departmentRepository).deleteById(id);
        verifyNoMoreInteractions(departmentRepository);
    }


    @Test
    void deleteDepartment_WhenDataIntegrityViolationException_ShouldPropagateException() {
        Long id = 15L;
        doThrow(new DataIntegrityViolationException("FK constraint")).when(departmentRepository).deleteById(id);
        DataIntegrityViolationException ex = assertThrows(
                DataIntegrityViolationException.class,
                () -> departmentService.deleteDepartment(id)
        );
        assertTrue(ex.getMessage().contains("FK constraint"));
        verify(departmentRepository).deleteById(id);
        verifyNoMoreInteractions(departmentRepository);
    }
}
