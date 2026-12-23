
package devops_maven_aba;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ElectricityController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/calculate")
    public String calculateBill(
            @RequestParam String name,
            @RequestParam int units,
            Model model) {

        if (name == null || name.trim().isEmpty()) {
            model.addAttribute("error", "Please enter consumer name.");
            return "index";
        }

        if (units < 0) {
            model.addAttribute("error", "Units cannot be negative.");
            return "index";
        }

        double totalBill = Electricity.calculateBill(units);

        double energyCharge = totalBill - 50;
        double fixedCharge = 50;

        model.addAttribute("consumerName", name.trim());
        model.addAttribute("units", units);
        model.addAttribute("energyCharge", energyCharge);
        model.addAttribute("fixedCharge", fixedCharge);
        model.addAttribute("totalBill", totalBill);

        return "index";
    }
}
