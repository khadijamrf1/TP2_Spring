package ma.ensaf.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PharmacienController {



    @GetMapping("/pharmacien/medicaments")
    public String medicaments() {
        return "medicaments";
    }
}
