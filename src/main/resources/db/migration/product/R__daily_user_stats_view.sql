CREATE OR REPLACE VIEW daily_user_stats AS
SELECT DATE(create_at) AS signup_date, COUNT(*) AS new_users
FROM nguoi_dung
GROUP BY DATE(create_at);