package com.madafakadib.todoapplication.repository;

import com.madafakadib.todoapplication.dto.NewStatusDto;
import com.madafakadib.todoapplication.dto.TaskDto;
import com.madafakadib.todoapplication.entity.Task;
import com.madafakadib.todoapplication.mapper.TaskRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;

@Repository
public class ToDoRepository {

    private final JdbcTemplate jdbcTemplate;

    public ToDoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

        public Task postTask(Task task) {
        String sql = "INSERT INTO tasks (name, description, status) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, new String[]{"id"});
            ps.setString(1, task.getName());
            ps.setString(2, task.getDescription());
            ps.setString(3, String.valueOf(task.getStatus()));
            return ps;
        }, keyHolder);
        task.setId(keyHolder.getKeyAs(Long.class));
            return task;
    }

    public List<Task> getAll() {
        String sql = "SELECT * FROM tasks";
        List<Task> tasks = jdbcTemplate.query(sql, new TaskRowMapper());
        return tasks;
    }


    public Task deleteTask(Long taskId) {
        String selectSql = "SELECT * FROM tasks WHERE id = ?";
        List<Task> tasks = jdbcTemplate.query(selectSql, new TaskRowMapper(), taskId);
        Task task = tasks.getFirst();
        String deleteSql = "DELETE FROM tasks WHERE id = ?";
        jdbcTemplate.update(deleteSql, taskId);
        return task;
    }

    public Task updateStatus(Long taskId, NewStatusDto newStatusDto) {
        String updateStatusSql = "UPDATE tasks SET status = ? WHERE id = ?";
        jdbcTemplate.update(updateStatusSql, newStatusDto.getStatus().name(), taskId);
        String selectSql = "SELECT * FROM tasks WHERE id = ?";
        List<Task> tasks = jdbcTemplate.query(selectSql, new TaskRowMapper(), taskId);
        return tasks.getFirst();
    }
}
