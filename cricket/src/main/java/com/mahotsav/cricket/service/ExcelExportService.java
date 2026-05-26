package com.mahotsav.cricket.service;

import com.mahotsav.cricket.entity.Player;
import com.mahotsav.cricket.entity.Team;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExcelExportService {
    
    public byte[] exportTeamsToExcel(List<Team> teams) throws IOException {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Teams");
            
            // Create header row
            Row headerRow = sheet.createRow(0);
            CellStyle headerStyle = createHeaderStyle(workbook);
            
            String[] headers = {"ID", "Team Name", "Institute", "Captain", "Vice Captain", 
                               "Pool Number", "Promoted", "Player Count"};
            
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }
            
            // Fill data rows
            int rowNum = 1;
            for (Team team : teams) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(team.getId());
                row.createCell(1).setCellValue(team.getTeamName());
                row.createCell(2).setCellValue(team.getInstituteName());
                row.createCell(3).setCellValue(team.getCaptain());
                row.createCell(4).setCellValue(team.getViceCaptain());
                row.createCell(5).setCellValue(team.getPoolNumber() != null ? team.getPoolNumber() : 0);
                row.createCell(6).setCellValue(team.getPromoted() ? "Yes" : "No");
                row.createCell(7).setCellValue(team.getPlayers().size());
            }
            
            // Auto-size columns
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }
            
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.write(outputStream);
            return outputStream.toByteArray();
        }
    }
    
    public byte[] exportPlayersToExcel(List<Player> players) throws IOException {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Players");
            
            // Create header row
            Row headerRow = sheet.createRow(0);
            CellStyle headerStyle = createHeaderStyle(workbook);
            
            String[] headers = {"ID", "Name", "Registration Number", "Year", 
                               "Branch", "Section", "Mobile Number", "Team"};
            
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }
            
            // Fill data rows
            int rowNum = 1;
            for (Player player : players) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(player.getId());
                row.createCell(1).setCellValue(player.getName());
                row.createCell(2).setCellValue(player.getRegistrationNumber());
                row.createCell(3).setCellValue(player.getYear());
                row.createCell(4).setCellValue(player.getBranch());
                row.createCell(5).setCellValue(player.getSection());
                row.createCell(6).setCellValue(player.getMobileNumber());
                row.createCell(7).setCellValue(
                    player.getTeam() != null ? player.getTeam().getTeamName() : "No Team"
                );
            }
            
            // Auto-size columns
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }
            
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.write(outputStream);
            return outputStream.toByteArray();
        }
    }
    
    private CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 12);
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        return style;
    }
}
