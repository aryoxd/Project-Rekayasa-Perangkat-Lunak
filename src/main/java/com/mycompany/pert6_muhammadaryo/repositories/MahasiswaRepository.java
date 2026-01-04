/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.pert6_muhammadaryo.repositories;

import com.mycompany.pert6_muhammadaryo.models.MahasiswaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author aryog
 */
@Repository
public interface MahasiswaRepository extends JpaRepository<MahasiswaModel, Integer>{
    
}
