package re.java_application_session09_bai02.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    @PostMapping("/change-guest-name")
    public String changeTheme(@RequestParam("guest_name") String guestName, Model model, HttpServletResponse response) {
        // tạo cookie
        Cookie guestCookie = new Cookie("guest_name", guestName);
        guestCookie.setMaxAge(7 * 24 * 60 * 60);
        guestCookie.setPath("/");
        response.addCookie(guestCookie);
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String homePage(@CookieValue(value = "guest_name", required = false) String guestName, Model model) {
        if (guestName == null) {
            model.addAttribute("msg", "Chào khách lạ!");
        } else {
            model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
        }
        return "home-page";
    }
}
