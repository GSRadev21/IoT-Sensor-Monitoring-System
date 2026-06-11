package org.example.dzi.PresentationLayer.Controllers;

import org.example.dzi.DataAccessLayer.Models.Item;
import org.example.dzi.BusinessLogicLayer.Service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @GetMapping
    public String listItems(Model model) {
        model.addAttribute("items", itemService.getAllItems());
        return "items";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("item", new Item());
        return "item-form";
    }

    @PostMapping
    public String createItem(@ModelAttribute Item item) {
        itemService.saveItem(item);
        return "redirect:/items";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        itemService.getItemById(id).ifPresent(existing -> model.addAttribute("item", existing));
        return "item-form";
    }

    @PostMapping("/update/{id}")
    public String updateItem(@PathVariable Long id, @ModelAttribute Item formItem) {
        itemService.getItemById(id).ifPresent(existing -> {
            existing.setLuminosity(formItem.getLuminosity());
            existing.setLedStatus(formItem.getLedStatus());
            itemService.saveItem(existing);
        });
        return "redirect:/items";
    }

    @GetMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        itemService.deleteItem(id);
        return "redirect:/items";
    }

    @GetMapping("/chart")
    public String showChart(Model model) {
        List<Item> items = itemService.getAllItems();
        model.addAttribute("items", items);
        return "chart";
    }




}
