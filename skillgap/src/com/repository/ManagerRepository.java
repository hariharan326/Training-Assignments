package com.repository;

import com.dto.TeamSkillDto;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ManagerRepository {

    public List<TeamSkillDto> getTeamSkills(int userId) {
        List<TeamSkillDto> list = new ArrayList<>();
        String sql = "select es.id, u.full_name, s.name, es.current_level, es.last_assessed " +
                "from manager m " +
                "join employee e on e.manager_id = m.id " +
                "join app_user u on e.app_user_id = u.id " +
                "join employee_skill es on es.employee_id = e.id " +
                "join skill s on es.skill_id = s.id " +
                "where m.app_user_id = ? " +
                "order by u.full_name";
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, userId);
            ResultSet rst = stmt.executeQuery();
            while (rst.next()) {
                list.add(new TeamSkillDto(
                        rst.getInt("id"),
                        rst.getString("full_name"),
                        rst.getString("name"),
                        rst.getInt("current_level"),
                        rst.getString("last_assessed")));
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return list;
    }

    public void assessSkill(int userId, int employeeSkillId, int level) {
        String updateSql = "update employee_skill set current_level = ?, last_assessed = curdate() " +
                "where id = ?";
        String insertSql = "insert into assessment(employee_skill_id, manager_id) " +
                "select ?, id from manager where app_user_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            // both queries must succeed together
            con.setAutoCommit(false);
            try {
                PreparedStatement update = con.prepareStatement(updateSql);
                update.setInt(1, level);
                update.setInt(2, employeeSkillId);
                update.executeUpdate();

                PreparedStatement insert = con.prepareStatement(insertSql);
                insert.setInt(1, employeeSkillId);
                insert.setInt(2, userId);
                insert.executeUpdate();

                con.commit();
                System.out.println("Assessment saved");
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}