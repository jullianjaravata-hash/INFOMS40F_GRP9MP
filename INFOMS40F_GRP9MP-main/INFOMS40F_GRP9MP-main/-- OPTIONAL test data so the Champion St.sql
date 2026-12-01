-- OPTIONAL test data so the Champion Stats tab has something to show.
-- Run in MySQL Workbench / the mysql client AFTER selecting the database:  USE leaguechampreport;
-- Numbers are made up (not real Riot data). Needs the champions Ahri, Yasuo and Thresh to exist.

-- Patches (skipped if the patch number already exists)
INSERT IGNORE INTO Patch (patch_number, release_date, total_games_analyzed, patch_notes_summary) VALUES
('26.19', '2026-10-01', 480000, 'Sample patch'),
('26.20', '2026-10-15', 495000, 'Sample patch'),
('26.21', '2026-10-29', 470000, 'Sample patch');

-- Stats rows
INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT champion_code, '26.19', 'Mid', 38000, 19500, 14000 FROM Champion WHERE champion_name = 'Ahri';

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT champion_code, '26.20', 'Mid', 36500, 18100, 15500 FROM Champion WHERE champion_name = 'Ahri';

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT champion_code, '26.19', 'Top', 21000, 10300, 30000 FROM Champion WHERE champion_name = 'Yasuo';

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT champion_code, '26.19', 'Support', 33000, 16400, 19000 FROM Champion WHERE champion_name = 'Thresh';


USE leaguechampreport;

-- clear old test stats
DELETE FROM Champion_Patch_Stats WHERE stat_code > 0;

-- seven patches, two weeks apart
INSERT IGNORE INTO Patch (patch_number, release_date, total_games_analyzed, patch_notes_summary) VALUES
('26.15', '2026-08-06', 420000 + FLOOR(RAND() * 100000), 'Sample patch: item adjustments'),
('26.16', '2026-08-20', 420000 + FLOOR(RAND() * 100000), 'Sample patch: jungle tuning'),
('26.17', '2026-09-03', 420000 + FLOOR(RAND() * 100000), 'Sample patch: mid lane buffs'),
('26.18', '2026-09-17', 420000 + FLOOR(RAND() * 100000), 'Sample patch: support changes'),
('26.19', '2026-10-01', 420000 + FLOOR(RAND() * 100000), 'Sample patch: marksman buffs'),
('26.20', '2026-10-15', 420000 + FLOOR(RAND() * 100000), 'Sample patch: assassin nerfs'),
('26.21', '2026-10-29', 420000 + FLOOR(RAND() * 100000), 'Sample patch: small mage adjustment');

-- stats: every champion x every patch x every lane
INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT champion_code, patch_number, lane, games,
       FLOOR(games * (0.44 + MOD(games, 13) / 100.0)),
       bans
FROM (
    SELECT c.champion_code, p.patch_number, l.lane,
           5000 + MOD(CRC32(CONCAT(c.champion_code, '-', p.patch_number, '-', l.lane)), 40000) AS games,
           MOD(CRC32(CONCAT(l.lane, '-', p.patch_number, '-', c.champion_code)), 30000) AS bans
    FROM Champion c
    CROSS JOIN Patch p
    CROSS JOIN (SELECT 'Top' AS lane UNION ALL SELECT 'Jungle' UNION ALL SELECT 'Mid'
                UNION ALL SELECT 'Bot' UNION ALL SELECT 'Support') l
    WHERE c.champion_name IN ('Ahri', 'Yasuo', 'Thresh')
      AND p.patch_number IN ('26.15', '26.16', '26.17', '26.18', '26.19', '26.20', '26.21')
) t;

-- check: expect 21 per lane, 105 total
SELECT lane, COUNT(*) AS row_count FROM Champion_Patch_Stats GROUP BY lane ORDER BY lane;
SELECT COUNT(*) AS total_rows FROM Champion_Patch_Stats;
