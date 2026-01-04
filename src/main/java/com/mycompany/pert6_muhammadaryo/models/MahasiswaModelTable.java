/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pert6_muhammadaryo.models;

import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author aryog
 */
public class MahasiswaModelTable extends AbstractTableModel{
    private List<MahasiswaModel> mhsList;
    private String[] columnNames = {"ID", "NPM", "Nama", "Semester", "IPK"};
    
    public MahasiswaModelTable(List<MahasiswaModel> mhsList){
        this.mhsList = mhsList;
    }
    
    @Override
    public int getRowCount() {
        return mhsList.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        MahasiswaModel mahasiswa = mhsList.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return mahasiswa.getId();
            case 1:
                return mahasiswa.getNpm();
            case 2:
                return mahasiswa.getNama();
            case 3:
                return mahasiswa.getSemester();
            case 4:
                return mahasiswa.getIpk();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    
    public void setMahasiswaList(List<MahasiswaModel> mahasiswaList) {
        this.mhsList = mahasiswaList;
        fireTableDataChanged();
    }   
}
