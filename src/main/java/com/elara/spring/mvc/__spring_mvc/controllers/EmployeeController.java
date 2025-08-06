package com.elara.spring.mvc.__spring_mvc.controllers;

import com.elara.spring.mvc.__spring_mvc.entities.Employee;
import com.elara.spring.mvc.__spring_mvc.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/employees")
@SessionAttributes({ "employee" })
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    public String listAll(Model model) {
        model.addAttribute("title", "Listado de empleados");
        model.addAttribute("employees", service.listAll());
        return "list";
    }

    @GetMapping("/form")
    public String formCreate(Model model) {
        model.addAttribute("title", "Formulario de empleados");
        model.addAttribute("employee", new Employee());
        return "form";
    }

    @PostMapping
    public String processForm(@Valid Employee employee, BindingResult result, Model model, RedirectAttributes redirect, SessionStatus status) {
        if(result.hasErrors()) {
            model.addAttribute("title", "Formulario de empleados (validación)");
            return "form";
        }
        String mensaje = (employee.getId() != null && employee.getId() > 0)
                ? "Empleado " + employee.getName() + " editado correctamente"
                : "Empleado " + employee.getName() +" creado correctamente";
        service.save(employee);
        status.setComplete();
        redirect.addFlashAttribute("success", mensaje);
        return "redirect:/employees";
    }

    @GetMapping("/form-update/{id}")
    public String formUpdate(@PathVariable Long id, Model model, RedirectAttributes redirect){
        Optional<Employee> employeeOpt = service.findById(id);
        if(employeeOpt.isPresent()) {
            model.addAttribute("title", "Editar empleados");
            model.addAttribute("employee", employeeOpt.get());
            return "form";
        }else{
            redirect.addFlashAttribute("error", "Empleado con id: " + id + " no se encontró!");
            return "redirect:/employees";
        }
    }

    @GetMapping("/form-delete/{id}")
    public String formDelete(@PathVariable Long id,RedirectAttributes redirect){
        Optional<Employee> employeeOpt = service.findById(id);
        if(employeeOpt.isPresent()) {
            service.deleteById(id);
            redirect.addFlashAttribute("success", "Empleado: " + employeeOpt.get().getName() + " eliminado correctamente");
        }else{
            redirect.addFlashAttribute("error", "Empleado no encontrado");
        }
        return "redirect:/employees";

    }

}
