package complaintSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import complaintSystem.ComplaintSystemApplication;
import complaintSystem.Entity.Complaints;
import complaintSystem.Entity.Users;
import complaintSystem.Repository.ComplaintRepository;
import complaintSystem.Repository.UserRepository;
import jakarta.servlet.http.HttpSession;

@Controller
public class CageController {

    private final ComplaintSystemApplication complaintSystemApplication;

    @Autowired
    private UserRepository repository;
    @Autowired
    private ComplaintRepository complaintRepository;

    CageController(ComplaintSystemApplication complaintSystemApplication) {
        this.complaintSystemApplication = complaintSystemApplication;
    }

    // show register page
    @GetMapping("/register")
    public String register() {
    	  System.out.println("REGISTER API HIT");
        return "register";   // register.html
    }

    // handle form submission
    @PostMapping("/register")
    public String registerUser(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String pwd1,
            @RequestParam String pwd2) {
    	  System.out.println("REGISTER API HIT");
    	  Users verify = repository.findByEmail(email);
        if (!pwd1.equals(pwd2)||verify!=null) {
        	System.out.println("register");
            return "register";
        }

        Users user = new Users();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(pwd1);
        user.setRole("USER");
        
        repository.save(user);
        System.out.println("login");
        return "redirect:/login";   // home.html after registration
    }
    @GetMapping("/login")
    public String login() {
    	return "login";
    }
    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String pwd,HttpSession session, Model model) {
    	Users user = repository.findByEmailAndPassword(email, pwd);
    	if(user!=null) {
    		session.setAttribute("LoginUser", user);
    		System.out.println("home");
    		return "redirect:/home";
    	}
    	model.addAttribute("error","Invalid User or password");
    	System.out.println("login");
    	return "login";
    }
   
    @GetMapping("/home")
    public String home(HttpSession session,Model model) {
    	Users user=(Users)session.getAttribute("LoginUser");
    	if(user==null) {
    		return "redirect:/login";
    	}
    	 long total = complaintRepository.count();
    	    long pending = complaintRepository.countByStatus("PENDING");
    	    long resolved = complaintRepository.countByStatus("RESOLVED");

    	    // latest complaints
    	    List<Complaints> latest = complaintRepository.findTop5ByOrderByIdDesc();

    	    model.addAttribute("username", user.getName());
    	    model.addAttribute("total", total);
    	    model.addAttribute("pending", pending);
    	    model.addAttribute("resolved", resolved);
    	    model.addAttribute("complaints", latest);

    	    return "home";

    }
    
    @GetMapping("/logout")
    public String logOut(HttpSession session) {
    	session.invalidate();
    	return "redirect:/login";
    }
    
    
    @PostMapping("/submitComplaint")
    public String submitComplaint(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String category,
            HttpSession session) {

        Users user = (Users) session.getAttribute("LoginUser");

        if(user == null){
            return "redirect:/login";
        }

        Complaints complaint = new Complaints();

        complaint.setTitle(title);
        complaint.setDescription(description);
        complaint.setCategory(category);
        complaint.setStatus("PENDING");

        complaint.setUser(user);   // ⭐ mapping magic ⭐

        complaintRepository.save(complaint);

        return "redirect:/home";
    }
    @GetMapping("/submitComplaint")
    public String submitPage(HttpSession session, Model model) {

        Users user = (Users) session.getAttribute("LoginUser");

        if(user == null){
            return "redirect:/login";
        }

        model.addAttribute("username", user.getName());

        return "submitComplaint";
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
