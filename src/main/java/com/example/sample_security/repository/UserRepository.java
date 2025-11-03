package com.example.sample_security.repository;

@Repository
public class UserRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public User findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        List<User> users = jdbcTemplate.query(sql, new Object[]{username}, new UserRowMapper());
        return users.isEmpty() ? null : users.get(0);
    }

    private class UserRowMapper implements RowMapper<User> {
        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            User user = new User(
                    rs.getLong("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("email"),
                    rs.getBoolean("enabled")
            );
            user.setRoles(getUserRoles(user.getId()));
            return user;
        }
    }

    private List<Role> getUserRoles(Long userId) {
        String sql = "SELECT r.* FROM roles r " +
                "JOIN user_roles ur ON r.id = ur.role_id " +
                "WHERE ur.user_id = ?";
        return jdbcTemplate.query(sql, new Object[]{userId}, new RoleRowMapper());
    }

    private class RoleRowMapper implements RowMapper<Role> {
        @Override
        public Role mapRow(ResultSet rs, int rowNum) throws SQLException {
            Role role = new Role(rs.getLong("id"), rs.getString("name"));
            role.setPrivileges(getRolePrivileges(role.getId()));
            return role;
        }
    }

    private List<Privilege> getRolePrivileges(Long roleId) {
        String sql = "SELECT p.* FROM privileges p " +
                "JOIN role_privileges rp ON p.id = rp.privilege_id " +
                "WHERE rp.role_id = ?";
        return jdbcTemplate.query(sql, new Object[]{roleId},
                (rs, rowNum) -> new Privilege(rs.getLong("id"), rs.getString("name")));
    }
}