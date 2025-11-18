package ma.ensaf.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeContoller {

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("message", "Bienvenue dans la gestion de pharmacie !");
        return "home";
    }
}
