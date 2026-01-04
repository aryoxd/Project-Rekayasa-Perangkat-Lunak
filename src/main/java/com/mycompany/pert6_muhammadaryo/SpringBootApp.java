/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pert6_muhammadaryo;

import com.mycompany.pert6_muhammadaryo.controllers.MahasiswaController;
import com.mycompany.pert6_muhammadaryo.services.MahasiswaService;
import com.mycompany.pert6_muhammadaryo.utils.DatabaseConnection;
import com.mycompany.pert6_muhammadaryo.views.MahasiswaView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

/**
 *
 * @author aryog
 */
@SpringBootApplication
public class SpringBootApp implements ApplicationRunner{
    @Autowired
    private MahasiswaService mahasiswaService;
    
    public static void main(String[] args) {
        System.setProperty("java.awt.headless", "false"); // Disable headless mode
        
        // Start the Spring Application and get the application context
        ApplicationContext context = SpringApplication.run(SpringBootApp.class, args);
        
        // Instantiate the view and inject the controller manually
        MahasiswaController controller = context.getBean(MahasiswaController.class);
        MahasiswaView mahasiswaView = new MahasiswaView(controller);
        mahasiswaView.setVisible(true);
    }
    
    @Override
    public void run(ApplicationArguments args) throws Exception {

    }
}
