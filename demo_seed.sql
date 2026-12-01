USE leaguechampreport;

INSERT INTO Champion (champion_name, title, class, resource_type, base_HP, attack_range, release_date, active)
SELECT 'Garen', 'The Might of Demacia', 'Fighter', 'None', 690, 175, '2009-04-21', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Champion WHERE champion_name = 'Garen');

INSERT INTO Champion (champion_name, title, class, resource_type, base_HP, attack_range, release_date, active)
SELECT 'Darius', 'The Hand of Noxus', 'Fighter', 'Mana', 652, 175, '2012-05-23', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Champion WHERE champion_name = 'Darius');

INSERT INTO Champion (champion_name, title, class, resource_type, base_HP, attack_range, release_date, active)
SELECT 'Lee Sin', 'The Blind Monk', 'Fighter', 'Energy', 645, 125, '2011-04-01', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Champion WHERE champion_name = 'Lee Sin');

INSERT INTO Champion (champion_name, title, class, resource_type, base_HP, attack_range, release_date, active)
SELECT 'Lux', 'The Lady of Luminosity', 'Mage', 'Mana', 560, 550, '2010-10-19', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Champion WHERE champion_name = 'Lux');

INSERT INTO Champion (champion_name, title, class, resource_type, base_HP, attack_range, release_date, active)
SELECT 'Jinx', 'The Loose Cannon', 'Marksman', 'Mana', 630, 525, '2013-10-10', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Champion WHERE champion_name = 'Jinx');

INSERT INTO Champion (champion_name, title, class, resource_type, base_HP, attack_range, release_date, active)
SELECT 'Ezreal', 'The Prodigal Explorer', 'Marksman', 'Mana', 600, 550, '2010-03-16', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Champion WHERE champion_name = 'Ezreal');

INSERT INTO Champion (champion_name, title, class, resource_type, base_HP, attack_range, release_date, active)
SELECT 'Leona', 'The Radiant Dawn', 'Tank', 'Mana', 646, 125, '2011-07-13', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Champion WHERE champion_name = 'Leona');

INSERT INTO Champion (champion_name, title, class, resource_type, base_HP, attack_range, release_date, active)
SELECT 'Jhin', 'The Virtuoso', 'Marksman', 'None', 655, 550, '2016-02-01', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Champion WHERE champion_name = 'Jhin');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Essence Theft', 'P', 'Heals Ahri after she hits enemies with abilities.', 0 FROM Champion c
WHERE c.champion_name = 'Ahri' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'P');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Orb of Deception', 'Q', 'Sends out and pulls back an orb dealing magic damage.', 7 FROM Champion c
WHERE c.champion_name = 'Ahri' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'Q');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Fox-Fire', 'W', 'Releases fox-fires that target nearby enemies.', 9 FROM Champion c
WHERE c.champion_name = 'Ahri' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'W');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Charm', 'E', 'Blows a kiss that charms the first enemy hit.', 14 FROM Champion c
WHERE c.champion_name = 'Ahri' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'E');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Spirit Rush', 'R', 'Dashes forward and fires essence bolts.', 120 FROM Champion c
WHERE c.champion_name = 'Ahri' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'R');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Way of the Wanderer', 'P', 'Builds a shield after moving enough distance.', 0 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'P');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Steel Tempest', 'Q', 'Thrusts forward; third cast launches a whirlwind.', 4 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'Q');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Wind Wall', 'W', 'Creates a wall that blocks enemy projectiles.', 26 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'W');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Sweeping Blade', 'E', 'Dashes through a target enemy.', 0.5 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'E');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Last Breath', 'R', 'Blinks to an airborne enemy champion.', 70 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'R');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Damnation', 'P', 'Collects souls from dying units to gain permanent stats.', 0 FROM Champion c
WHERE c.champion_name = 'Thresh' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'P');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Death Sentence', 'Q', 'Throws a scythe that pulls the first enemy hit.', 20 FROM Champion c
WHERE c.champion_name = 'Thresh' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'Q');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Dark Passage', 'W', 'Throws a lantern that shields and pulls allies.', 22 FROM Champion c
WHERE c.champion_name = 'Thresh' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'W');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Flay', 'E', 'Pushes or pulls enemies in a line.', 9 FROM Champion c
WHERE c.champion_name = 'Thresh' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'E');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'The Box', 'R', 'Creates a prison of walls that slows enemies.', 120 FROM Champion c
WHERE c.champion_name = 'Thresh' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'R');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Contempt for the Weak', 'P', 'Deals bonus damage to low-health enemies.', 10 FROM Champion c
WHERE c.champion_name = 'Zed' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'P');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Razor Shuriken', 'Q', 'Throws shurikens through enemies in a line.', 6 FROM Champion c
WHERE c.champion_name = 'Zed' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'Q');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Living Shadow', 'W', 'Creates a shadow that copies his abilities.', 20 FROM Champion c
WHERE c.champion_name = 'Zed' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'W');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Shadow Slash', 'E', 'Slashes around Zed and his shadows.', 5 FROM Champion c
WHERE c.champion_name = 'Zed' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'E');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Death Mark', 'R', 'Marks a target and detonates damage after a delay.', 120 FROM Champion c
WHERE c.champion_name = 'Zed' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'R');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Perseverance', 'P', 'Regenerates health when not recently damaged.', 0 FROM Champion c
WHERE c.champion_name = 'Garen' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'P');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Decisive Strike', 'Q', 'Gains speed and silences the next attacked enemy.', 8 FROM Champion c
WHERE c.champion_name = 'Garen' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'Q');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Courage', 'W', 'Gains damage reduction and a brief shield.', 23 FROM Champion c
WHERE c.champion_name = 'Garen' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'W');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Judgment', 'E', 'Spins his sword, hitting nearby enemies.', 9 FROM Champion c
WHERE c.champion_name = 'Garen' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'E');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Demacian Justice', 'R', 'Executes an enemy champion with low health.', 120 FROM Champion c
WHERE c.champion_name = 'Garen' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'R');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Hemorrhage', 'P', 'Attacks and abilities cause stacking bleeds.', 0 FROM Champion c
WHERE c.champion_name = 'Darius' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'P');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Decimate', 'Q', 'Swings his axe, healing from the outer edge.', 9 FROM Champion c
WHERE c.champion_name = 'Darius' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'Q');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Crippling Strike', 'W', 'Empowers his next attack to slow the target.', 5 FROM Champion c
WHERE c.champion_name = 'Darius' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'W');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Apprehend', 'E', 'Pulls enemies toward him.', 24 FROM Champion c
WHERE c.champion_name = 'Darius' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'E');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Noxian Guillotine', 'R', 'Leaps to deal true damage that resets on kills.', 120 FROM Champion c
WHERE c.champion_name = 'Darius' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'R');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Flurry', 'P', 'Attacks twice quickly after using an ability.', 0 FROM Champion c
WHERE c.champion_name = 'Lee Sin' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'P');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Sonic Wave', 'Q', 'Fires a wave, then dashes to the marked target.', 11 FROM Champion c
WHERE c.champion_name = 'Lee Sin' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'Q');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Safeguard', 'W', 'Dashes to an ally and gains a shield.', 12 FROM Champion c
WHERE c.champion_name = 'Lee Sin' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'W');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Tempest', 'E', 'Slams the ground, revealing and slowing enemies.', 10 FROM Champion c
WHERE c.champion_name = 'Lee Sin' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'E');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Dragon''s Rage', 'R', 'Kicks a champion, damaging those it collides with.', 90 FROM Champion c
WHERE c.champion_name = 'Lee Sin' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'R');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Illumination', 'P', 'Marks enemies so her next attack deals bonus damage.', 0 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'P');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Light Binding', 'Q', 'Fires a binding orb that roots up to two enemies.', 11 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'Q');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Prismatic Barrier', 'W', 'Throws a wand that shields allies.', 14 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'W');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Lucent Singularity', 'E', 'Creates a zone that slows and then detonates.', 10 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'E');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Final Spark', 'R', 'Fires a long beam dealing heavy damage.', 80 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'R');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Get Excited!', 'P', 'Gains speed and attack speed after a takedown.', 0 FROM Champion c
WHERE c.champion_name = 'Jinx' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'P');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Switcheroo!', 'Q', 'Swaps between minigun and rocket launcher.', 0.9 FROM Champion c
WHERE c.champion_name = 'Jinx' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'Q');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Zap!', 'W', 'Fires a shock blast that slows the first enemy hit.', 8 FROM Champion c
WHERE c.champion_name = 'Jinx' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'W');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Flame Chompers!', 'E', 'Throws chompers that snare enemies.', 24 FROM Champion c
WHERE c.champion_name = 'Jinx' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'E');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Super Mega Death Rocket!', 'R', 'Fires a global rocket that scales with distance.', 85 FROM Champion c
WHERE c.champion_name = 'Jinx' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'R');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Rising Spell Force', 'P', 'Landing spells increases attack speed.', 0 FROM Champion c
WHERE c.champion_name = 'Ezreal' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'P');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Mystic Shot', 'Q', 'Fires a bolt that reduces his other cooldowns.', 5.5 FROM Champion c
WHERE c.champion_name = 'Ezreal' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'Q');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Essence Flux', 'W', 'Fires a bolt that marks and detonates.', 8 FROM Champion c
WHERE c.champion_name = 'Ezreal' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'W');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Arcane Shift', 'E', 'Teleports and fires a bolt at a nearby enemy.', 26 FROM Champion c
WHERE c.champion_name = 'Ezreal' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'E');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Trueshot Barrage', 'R', 'Fires a global barrage of energy.', 120 FROM Champion c
WHERE c.champion_name = 'Ezreal' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'R');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Sunlight', 'P', 'Marked enemies take bonus damage from allies.', 0 FROM Champion c
WHERE c.champion_name = 'Leona' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'P');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Shield of Daybreak', 'Q', 'Empowers her next attack to stun.', 5 FROM Champion c
WHERE c.champion_name = 'Leona' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'Q');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Eclipse', 'W', 'Gains resistances then damages nearby enemies.', 14 FROM Champion c
WHERE c.champion_name = 'Leona' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'W');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Zenith Blade', 'E', 'Fires a sword and dashes to the enemy hit.', 12 FROM Champion c
WHERE c.champion_name = 'Leona' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'E');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Solar Flare', 'R', 'Calls down a beam that slows and stuns.', 90 FROM Champion c
WHERE c.champion_name = 'Leona' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'R');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Whisper', 'P', 'Fourth shot deals bonus damage and reloads slowly.', 0 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'P');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Dancing Grenade', 'Q', 'Throws a grenade that bounces between enemies.', 6 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'Q');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Deadly Flourish', 'W', 'Fires a piercing shot that roots marked targets.', 12 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'W');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Captive Audience', 'E', 'Places a trap that slows and bursts.', 18 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'E');

INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)
SELECT c.champion_code, 'Curtain Call', 'R', 'Takes control to fire four powerful shots.', 120 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM champion_ability a WHERE a.champion_code = c.champion_code AND a.key_slot = 'R');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Infinity Edge', 'Greatly increases critical strike damage.', 3400, 'Attack Damage', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Infinity Edge');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Bloodthirster', 'Grants life steal and a shield when full.', 3400, 'Attack Damage', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Bloodthirster');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Phantom Dancer', 'Grants attack speed and a ghosted state.', 2600, 'Attack Damage', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Phantom Dancer');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Kraken Slayer', 'Every third attack deals bonus true damage.', 3400, 'Attack Damage', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Kraken Slayer');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Youmuu''s Ghostblade', 'Grants lethality and bonus movement speed.', 2700, 'Attack Damage', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Youmuu''s Ghostblade');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Rabadon''s Deathcap', 'Greatly increases total ability power.', 3500, 'Ability Power', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Rabadon''s Deathcap');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Luden''s Companion', 'Grants burst damage after using abilities.', 3000, 'Ability Power', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Luden''s Companion');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Zhonya''s Hourglass', 'Active makes you invulnerable for a short time.', 3250, 'Ability Power', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Zhonya''s Hourglass');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Void Staff', 'Grants magic penetration.', 3000, 'Ability Power', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Void Staff');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Shadowflame', 'Grants magic penetration against low-health shields.', 3000, 'Ability Power', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Shadowflame');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Sunfire Aegis', 'Burns nearby enemies and grants health.', 3200, 'Defense', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Sunfire Aegis');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Thornmail', 'Reflects damage and applies grievous wounds.', 2700, 'Defense', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Thornmail');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Warmog''s Armor', 'Grants large health and regeneration.', 3100, 'Defense', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Warmog''s Armor');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Randuin''s Omen', 'Slows attackers and reduces critical damage.', 2700, 'Defense', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Randuin''s Omen');

INSERT INTO item (item_name, description, gold_cost, item_category, active)
SELECT 'Guardian Angel', 'Revives you after dying once.', 3200, 'Defense', 1 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM item WHERE item_name = 'Guardian Angel');

INSERT INTO Patch (patch_number, release_date, total_games_analyzed, patch_notes_summary)
SELECT '26.19', '2026-09-09', 2450, 'Early season balance pass focused on top lane.' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Patch WHERE patch_number = '26.19');

INSERT INTO Patch (patch_number, release_date, total_games_analyzed, patch_notes_summary)
SELECT '26.20', '2026-09-23', 2610, 'Marksman tuning and mage adjustments.' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Patch WHERE patch_number = '26.20');

INSERT INTO Patch (patch_number, release_date, total_games_analyzed, patch_notes_summary)
SELECT '26.21', '2026-10-07', 2530, 'Fighter nerfs and jungle buffs.' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Patch WHERE patch_number = '26.21');

INSERT INTO Patch (patch_number, release_date, total_games_analyzed, patch_notes_summary)
SELECT '26.22', '2026-10-21', 2700, 'Support and enchanter updates.' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Patch WHERE patch_number = '26.22');

INSERT INTO Patch (patch_number, release_date, total_games_analyzed, patch_notes_summary)
SELECT '26.23', '2026-11-04', 2580, 'Mobility tweaks and item cost changes.' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Patch WHERE patch_number = '26.23');

INSERT INTO Patch (patch_number, release_date, total_games_analyzed, patch_notes_summary)
SELECT '26.24', '2026-11-18', 2640, 'End of season balance across several champions.' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM Patch WHERE patch_number = '26.24');

INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description)
SELECT '26.19', c.champion_code, 'Nerf', 'Wind Wall cooldown increased' FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Patch_Change pc WHERE pc.patch_number = '26.19' AND pc.champion_code = c.champion_code AND pc.change_type = 'Nerf');

INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description)
SELECT '26.19', c.champion_code, 'Buff', 'Death Sentence range increased' FROM Champion c
WHERE c.champion_name = 'Thresh' AND NOT EXISTS (SELECT 1 FROM Patch_Change pc WHERE pc.patch_number = '26.19' AND pc.champion_code = c.champion_code AND pc.change_type = 'Buff');

INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description)
SELECT '26.20', c.champion_code, 'Buff', 'Attack speed ramp bonus increased' FROM Champion c
WHERE c.champion_name = 'Jinx' AND NOT EXISTS (SELECT 1 FROM Patch_Change pc WHERE pc.patch_number = '26.20' AND pc.champion_code = c.champion_code AND pc.change_type = 'Buff');

INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description)
SELECT '26.20', c.champion_code, 'Adjustment', 'Illumination damage rescaled' FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM Patch_Change pc WHERE pc.patch_number = '26.20' AND pc.champion_code = c.champion_code AND pc.change_type = 'Adjustment');

INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description)
SELECT '26.21', c.champion_code, 'Nerf', 'Bleed damage reduced' FROM Champion c
WHERE c.champion_name = 'Darius' AND NOT EXISTS (SELECT 1 FROM Patch_Change pc WHERE pc.patch_number = '26.21' AND pc.champion_code = c.champion_code AND pc.change_type = 'Nerf');

INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description)
SELECT '26.21', c.champion_code, 'Buff', 'Sonic Wave base damage increased' FROM Champion c
WHERE c.champion_name = 'Lee Sin' AND NOT EXISTS (SELECT 1 FROM Patch_Change pc WHERE pc.patch_number = '26.21' AND pc.champion_code = c.champion_code AND pc.change_type = 'Buff');

INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description)
SELECT '26.22', c.champion_code, 'Buff', 'Shield of Daybreak stun duration increased' FROM Champion c
WHERE c.champion_name = 'Leona' AND NOT EXISTS (SELECT 1 FROM Patch_Change pc WHERE pc.patch_number = '26.22' AND pc.champion_code = c.champion_code AND pc.change_type = 'Buff');

INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description)
SELECT '26.22', c.champion_code, 'Nerf', 'Mystic Shot damage reduced' FROM Champion c
WHERE c.champion_name = 'Ezreal' AND NOT EXISTS (SELECT 1 FROM Patch_Change pc WHERE pc.patch_number = '26.22' AND pc.champion_code = c.champion_code AND pc.change_type = 'Nerf');

INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description)
SELECT '26.23', c.champion_code, 'Adjustment', 'Whisper reload timing adjusted' FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM Patch_Change pc WHERE pc.patch_number = '26.23' AND pc.champion_code = c.champion_code AND pc.change_type = 'Adjustment');

INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description)
SELECT '26.23', c.champion_code, 'Buff', 'Steel Tempest cooldown lowered' FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Patch_Change pc WHERE pc.patch_number = '26.23' AND pc.champion_code = c.champion_code AND pc.change_type = 'Buff');

INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description)
SELECT '26.24', c.champion_code, 'Adjustment', 'Passive regen timing' FROM Champion c
WHERE c.champion_name = 'Garen' AND NOT EXISTS (SELECT 1 FROM Patch_Change pc WHERE pc.patch_number = '26.24' AND pc.champion_code = c.champion_code AND pc.change_type = 'Adjustment');

INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description)
SELECT '26.24', c.champion_code, 'Buff', 'Charm cooldown lowered' FROM Champion c
WHERE c.champion_name = 'Ahri' AND NOT EXISTS (SELECT 1 FROM Patch_Change pc WHERE pc.patch_number = '26.24' AND pc.champion_code = c.champion_code AND pc.change_type = 'Buff');

INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description)
SELECT '26.24', c.champion_code, 'Nerf', 'Q damage reduced' FROM Champion c
WHERE c.champion_name = 'Zed' AND NOT EXISTS (SELECT 1 FROM Patch_Change pc WHERE pc.patch_number = '26.24' AND pc.champion_code = c.champion_code AND pc.change_type = 'Nerf');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Mid', 416, 213, 339 FROM Champion c
WHERE c.champion_name = 'Ahri' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Mid', 457, 230, 380 FROM Champion c
WHERE c.champion_name = 'Ahri' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Mid', 460, 232, 386 FROM Champion c
WHERE c.champion_name = 'Ahri' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Mid', 432, 218, 366 FROM Champion c
WHERE c.champion_name = 'Ahri' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Mid', 441, 227, 406 FROM Champion c
WHERE c.champion_name = 'Ahri' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Mid', 432, 233, 336 FROM Champion c
WHERE c.champion_name = 'Ahri' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Mid', 330, 160, 534 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Top', 160, 75, 0 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Mid', 349, 162, 487 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Top', 156, 74, 0 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Mid', 324, 157, 484 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Top', 140, 68, 0 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Mid', 355, 173, 580 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Top', 164, 79, 0 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Mid', 320, 165, 446 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Top', 147, 76, 0 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Mid', 299, 156, 461 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Top', 153, 80, 0 FROM Champion c
WHERE c.champion_name = 'Yasuo' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Support', 371, 183, 228 FROM Champion c
WHERE c.champion_name = 'Thresh' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Support', 404, 199, 228 FROM Champion c
WHERE c.champion_name = 'Thresh' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Support', 400, 206, 254 FROM Champion c
WHERE c.champion_name = 'Thresh' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Support', 390, 198, 228 FROM Champion c
WHERE c.champion_name = 'Thresh' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Support', 408, 203, 268 FROM Champion c
WHERE c.champion_name = 'Thresh' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Support', 444, 219, 264 FROM Champion c
WHERE c.champion_name = 'Thresh' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Mid', 369, 181, 568 FROM Champion c
WHERE c.champion_name = 'Zed' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Mid', 403, 206, 541 FROM Champion c
WHERE c.champion_name = 'Zed' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Mid', 378, 193, 562 FROM Champion c
WHERE c.champion_name = 'Zed' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Mid', 370, 181, 732 FROM Champion c
WHERE c.champion_name = 'Zed' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Mid', 375, 190, 825 FROM Champion c
WHERE c.champion_name = 'Zed' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Mid', 266, 123, 846 FROM Champion c
WHERE c.champion_name = 'Zed' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Top', 306, 159, 116 FROM Champion c
WHERE c.champion_name = 'Garen' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Top', 335, 175, 103 FROM Champion c
WHERE c.champion_name = 'Garen' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Top', 322, 166, 118 FROM Champion c
WHERE c.champion_name = 'Garen' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Top', 279, 145, 114 FROM Champion c
WHERE c.champion_name = 'Garen' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Top', 270, 141, 106 FROM Champion c
WHERE c.champion_name = 'Garen' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Top', 320, 163, 130 FROM Champion c
WHERE c.champion_name = 'Garen' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Top', 301, 152, 319 FROM Champion c
WHERE c.champion_name = 'Darius' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Top', 263, 134, 293 FROM Champion c
WHERE c.champion_name = 'Darius' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Top', 262, 129, 291 FROM Champion c
WHERE c.champion_name = 'Darius' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Top', 271, 132, 288 FROM Champion c
WHERE c.champion_name = 'Darius' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Top', 291, 145, 331 FROM Champion c
WHERE c.champion_name = 'Darius' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Top', 264, 130, 343 FROM Champion c
WHERE c.champion_name = 'Darius' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Top');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Jungle', 359, 180, 172 FROM Champion c
WHERE c.champion_name = 'Lee Sin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Jungle');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Jungle', 400, 191, 130 FROM Champion c
WHERE c.champion_name = 'Lee Sin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Jungle');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Jungle', 363, 188, 155 FROM Champion c
WHERE c.champion_name = 'Lee Sin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Jungle');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Jungle', 434, 224, 134 FROM Champion c
WHERE c.champion_name = 'Lee Sin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Jungle');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Jungle', 396, 191, 131 FROM Champion c
WHERE c.champion_name = 'Lee Sin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Jungle');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Jungle', 395, 195, 130 FROM Champion c
WHERE c.champion_name = 'Lee Sin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Jungle');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Mid', 208, 106, 97 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Support', 233, 123, 0 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Mid', 193, 98, 97 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Support', 262, 136, 0 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Mid', 190, 94, 91 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Support', 221, 116, 0 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Mid', 189, 97, 83 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Support', 212, 109, 0 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Mid', 208, 105, 87 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Support', 221, 115, 0 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Mid', 233, 118, 102 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Mid');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Support', 213, 113, 0 FROM Champion c
WHERE c.champion_name = 'Lux' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Bot', 383, 201, 201 FROM Champion c
WHERE c.champion_name = 'Jinx' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Bot', 353, 196, 174 FROM Champion c
WHERE c.champion_name = 'Jinx' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Bot', 362, 198, 188 FROM Champion c
WHERE c.champion_name = 'Jinx' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Bot', 369, 196, 176 FROM Champion c
WHERE c.champion_name = 'Jinx' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Bot', 367, 192, 199 FROM Champion c
WHERE c.champion_name = 'Jinx' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Bot', 361, 186, 206 FROM Champion c
WHERE c.champion_name = 'Jinx' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Bot', 368, 182, 120 FROM Champion c
WHERE c.champion_name = 'Ezreal' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Bot', 409, 201, 135 FROM Champion c
WHERE c.champion_name = 'Ezreal' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Bot', 414, 196, 134 FROM Champion c
WHERE c.champion_name = 'Ezreal' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Bot', 390, 181, 126 FROM Champion c
WHERE c.champion_name = 'Ezreal' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Bot', 341, 156, 134 FROM Champion c
WHERE c.champion_name = 'Ezreal' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Bot', 351, 167, 124 FROM Champion c
WHERE c.champion_name = 'Ezreal' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Support', 288, 149, 146 FROM Champion c
WHERE c.champion_name = 'Leona' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Support', 309, 158, 184 FROM Champion c
WHERE c.champion_name = 'Leona' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Support', 256, 135, 175 FROM Champion c
WHERE c.champion_name = 'Leona' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Support', 323, 178, 187 FROM Champion c
WHERE c.champion_name = 'Leona' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Support', 263, 134, 156 FROM Champion c
WHERE c.champion_name = 'Leona' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Support', 309, 157, 156 FROM Champion c
WHERE c.champion_name = 'Leona' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Bot', 272, 136, 204 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.19', 'Support', 100, 50, 0 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.19' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Bot', 317, 161, 181 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.20', 'Support', 87, 44, 0 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.20' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Bot', 281, 142, 181 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.21', 'Support', 83, 41, 0 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.21' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Bot', 332, 166, 159 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.22', 'Support', 96, 47, 0 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.22' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Bot', 282, 146, 186 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.23', 'Support', 84, 41, 0 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.23' AND s.lane = 'Support');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Bot', 284, 143, 196 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Bot');

INSERT INTO Champion_Patch_Stats (champion_code, patch_number, lane, games_played, wins, bans)
SELECT c.champion_code, '26.24', 'Support', 100, 51, 0 FROM Champion c
WHERE c.champion_name = 'Jhin' AND NOT EXISTS (SELECT 1 FROM Champion_Patch_Stats s WHERE s.champion_code = c.champion_code AND s.patch_number = '26.24' AND s.lane = 'Support');

SELECT 'Champion' AS tbl, COUNT(*) AS total FROM Champion
UNION ALL SELECT 'champion_ability', COUNT(*) FROM champion_ability
UNION ALL SELECT 'item', COUNT(*) FROM item
UNION ALL SELECT 'Patch', COUNT(*) FROM Patch
UNION ALL SELECT 'Patch_Change', COUNT(*) FROM Patch_Change
UNION ALL SELECT 'Champion_Patch_Stats', COUNT(*) FROM Champion_Patch_Stats;
