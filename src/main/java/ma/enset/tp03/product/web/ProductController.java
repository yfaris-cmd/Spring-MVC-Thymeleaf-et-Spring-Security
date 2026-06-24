package ma.enset.tp03.product.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.enset.tp03.product.entities.Product;
import ma.enset.tp03.product.repositories.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private static final int LOW_STOCK_THRESHOLD = 10;

    private final ProductRepository productRepository;

    @GetMapping
    public String list(@RequestParam(required = false) String keyword, Model model) {
        List<Product> products = (keyword == null || keyword.isBlank())
                ? productRepository.findAll()
                : productRepository.search(keyword.trim());

        model.addAttribute("products", products);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("lowStockProducts", productRepository.findLowStock(LOW_STOCK_THRESHOLD));
        model.addAttribute("productCount", productRepository.count());
        return "products/index";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("pageTitle", "Nouveau produit");
        model.addAttribute("formAction", "/products");
        return "products/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("product") Product product,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Nouveau produit");
            model.addAttribute("formAction", "/products");
            return "products/form";
        }

        productRepository.save(product);
        redirectAttributes.addFlashAttribute("successMessage", "Produit ajoute avec succes.");
        return "redirect:/products";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        model.addAttribute("product", product);
        return "products/detail";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        model.addAttribute("product", product);
        model.addAttribute("pageTitle", "Modifier le produit");
        model.addAttribute("formAction", "/products/" + id);
        return "products/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("product") Product product,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Modifier le produit");
            model.addAttribute("formAction", "/products/" + id);
            return "products/form";
        }

        if (!id.equals(product.getId())) {
            throw new ProductNotFoundException(id);
        }

        productRepository.save(product);
        redirectAttributes.addFlashAttribute("successMessage", "Produit mis a jour avec succes.");
        return "redirect:/products";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        productRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Produit supprime avec succes.");
        return "redirect:/products";
    }
}
