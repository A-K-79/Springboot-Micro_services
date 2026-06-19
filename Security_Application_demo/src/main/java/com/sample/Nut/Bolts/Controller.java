package com.sample.Nut.Bolts;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
//@RequestMapping()
class Controller {
    @GetMapping()
    public String getHomeString() {
        return "Hello, World!";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String getAdminString() {
        return "Hello, Admin!";
    }

    @PreAuthorize("hasRole('USER1')")
    @GetMapping("/user1")
    public String getString() {
        return "Hello, USER1!";
    }
}