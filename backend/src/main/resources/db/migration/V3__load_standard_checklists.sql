-- Standard lists from the Asthivaara checklist document. Design lists are switched on by default.

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'DESIGN', 'Client Brief & Site Information', 1, true)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Client requirements and project scope documented'),
    (2, 'Site address, survey number and ownership details recorded'),
    (3, 'Site survey and measurements completed'),
    (4, 'North direction and road access verified'),
    (5, 'Existing site levels and surrounding conditions recorded'),
    (6, 'Soil investigation report obtained, where applicable'),
    (7, 'Applicable local regulations, setbacks and approval requirements reviewed'),
    (8, 'Budget, room requirements and project priorities confirmed'),
    (9, 'Client-specific requirements (Vastu, accessibility, sustainability, etc.) recorded where applicable')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'DESIGN', 'Concept & Planning', 2, true)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Space planning and room schedule prepared'),
    (2, 'Floor plans prepared for all proposed levels'),
    (3, 'Room sizes and circulation checked'),
    (4, 'Furniture layout and usability reviewed'),
    (5, 'Parking and vehicle movement checked'),
    (6, 'Staircase location, width and headroom reviewed'),
    (7, 'Natural lighting and ventilation reviewed'),
    (8, 'Toilet and kitchen locations reviewed'),
    (9, 'Openings and service shafts coordinated'),
    (10, 'Concept options presented and client comments recorded'),
    (11, 'Client approval of concept/floor plan obtained')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'DESIGN', 'Architectural Construction Drawings', 3, true)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Dimensioned floor plans completed'),
    (2, 'All elevations completed'),
    (3, 'Building sections completed'),
    (4, 'Floor levels, plinth levels and roof levels indicated'),
    (5, 'Door and window schedule prepared'),
    (6, 'Staircase plan and section details completed'),
    (7, 'Toilet and kitchen enlarged details completed'),
    (8, 'Balcony, sit-out, terrace and parapet details completed'),
    (9, 'Roof drainage and rainwater outlet details shown'),
    (10, 'Compound wall, gate and site development details included where applicable'),
    (11, 'Finishes and material specifications identified'),
    (12, 'Drawing dimensions and notes cross-checked')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'DESIGN', 'Structural Design & Drawings', 4, true)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Structural design basis and applicable codes confirmed by structural engineer'),
    (2, 'Soil report and foundation recommendations reviewed'),
    (3, 'Foundation layout and footing details completed'),
    (4, 'Column layout and column schedule completed'),
    (5, 'Beam layout and reinforcement details completed'),
    (6, 'Slab layout and reinforcement details completed'),
    (7, 'Staircase and retaining-wall details completed where applicable'),
    (8, 'Lintel, sunshade and other structural details completed'),
    (9, 'Structural calculations checked and approved by responsible engineer'),
    (10, 'Reinforcement grades, concrete grades and cover requirements specified'),
    (11, 'Architectural and structural drawings coordinated')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'DESIGN', 'Electrical Drawings', 5, true)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Lighting and fan layouts completed'),
    (2, 'Switchboard and socket locations coordinated with furniture and doors'),
    (3, 'Power points for kitchen and appliances shown'),
    (4, 'AC, geyser, exhaust, pump and other equipment points shown'),
    (5, 'TV, data, internet, CCTV and doorbell points shown where required'),
    (6, 'Distribution board and circuit layouts identified'),
    (7, 'Load schedule and cable specifications prepared by competent designer'),
    (8, 'Earthing and electrical protection provisions indicated'),
    (9, 'Electrical layout coordinated with structural and plumbing drawings')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'DESIGN', 'Plumbing, Drainage & Other Services Drawings', 6, true)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Water supply layout completed'),
    (2, 'Soil, waste and vent pipe layouts completed'),
    (3, 'Rainwater drainage and harvesting provisions shown'),
    (4, 'Sump, overhead tank and pump details provided'),
    (5, 'Septic tank/STP details included where applicable'),
    (6, 'Pipe sizes, slopes, levels and inspection chambers indicated'),
    (7, 'Toilet fixture layouts and plumbing points coordinated'),
    (8, 'AC drainage and service provisions shown where applicable'),
    (9, 'MEP openings, sleeves and shafts coordinated with structure'),
    (10, 'Service drawings checked for clashes with architectural and structural drawings')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'DESIGN', 'Drawing Coordination, Review & Issue', 7, true)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Architectural, structural and MEP drawings cross-checked'),
    (2, 'Column, beam, wall and opening positions coordinated'),
    (3, 'Floor levels, dimensions and staircase details consistent across drawings'),
    (4, 'Door/window sizes consistent across plans, elevations and schedules'),
    (5, 'Plumbing shafts and electrical routes coordinated'),
    (6, 'All required construction details and sections included'),
    (7, 'Drawing numbers, titles, dates and revision numbers added'),
    (8, 'Prepared-by and checked-by details recorded'),
    (9, 'Internal technical review completed'),
    (10, 'Client/consultant/statutory approvals obtained where required'),
    (11, 'Latest approved drawing set issued to site'),
    (12, 'Superseded drawings withdrawn or clearly marked obsolete')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'Pre-Construction & Site Setup', 1, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Approved drawings and specifications available at site'),
    (2, 'Site boundaries and dimensions verified'),
    (3, 'Site levels and benchmarks established'),
    (4, 'Building layout and reference lines established'),
    (5, 'Site access, storage and material stacking areas arranged'),
    (6, 'Temporary water and electricity arranged'),
    (7, 'Safety signage, PPE and first-aid arrangements provided'),
    (8, 'Required permits and statutory approvals verified'),
    (9, 'Baseline programme and work sequence communicated')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'Setting Out, Excavation & Foundation', 2, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Building grid and column centre lines marked'),
    (2, 'Set-out dimensions and diagonals checked'),
    (3, 'Excavation location, dimensions and depth checked'),
    (4, 'Founding soil condition and level verified by responsible engineer'),
    (5, 'Water removal/dewatering arranged where necessary'),
    (6, 'Excavation safety and side stability checked'),
    (7, 'PCC thickness, level and dimensions checked'),
    (8, 'Footing reinforcement size, spacing and placement checked against approved drawings'),
    (9, 'Reinforcement cover blocks and laps/anchorage checked'),
    (10, 'Column starter bars position and alignment checked'),
    (11, 'Formwork dimensions, stability and cleanliness checked'),
    (12, 'Concrete grade and approved mix confirmed'),
    (13, 'Pre-pour inspection and approval recorded'),
    (14, 'Concrete delivery, placement and compaction monitored'),
    (15, 'Cube/slump tests conducted and recorded as specified'),
    (16, 'Curing and backfilling carried out as specified')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'Plinth, Backfilling & Ground Floor Preparation', 3, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Plinth beam reinforcement and formwork checked'),
    (2, 'Plinth beam dimensions and levels verified'),
    (3, 'Concrete placement, compaction and curing monitored'),
    (4, 'Below-plinth waterproofing/DPC completed where specified'),
    (5, 'Anti-termite treatment completed where specified'),
    (6, 'Approved filling material used'),
    (7, 'Filling placed in layers and compacted'),
    (8, 'Compaction/testing records maintained where specified'),
    (9, 'Plinth level and floor formation level verified'),
    (10, 'Underground service pipes and sleeves installed and tested before covering')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'Columns, Beams, Slabs & RCC Frame', 4, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Column size, location, reinforcement and alignment checked'),
    (2, 'Beam sizes, reinforcement, anchorage and stirrup spacing checked'),
    (3, 'Slab thickness, reinforcement and cover checked'),
    (4, 'Reinforcement laps, development length and couplers checked as detailed'),
    (5, 'Shuttering dimensions, line, level, props and stability checked'),
    (6, 'Openings, sleeves and embedded items coordinated'),
    (7, 'Electrical conduits and plumbing sleeves checked before concrete'),
    (8, 'Concrete grade and approved mix confirmed'),
    (9, 'Pre-pour checklist and engineer approval recorded'),
    (10, 'Concrete placement and vibration monitored'),
    (11, 'Slump and cube tests recorded as specified'),
    (12, 'Concrete curing carried out as specified'),
    (13, 'De-shuttering/reshoring carried out only as per engineer''s instruction'),
    (14, 'RCC defects inspected and corrective action approved')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'Masonry & Blockwork', 5, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Block/brick type, quality and dimensions verified'),
    (2, 'Wall thickness and location checked against drawings'),
    (3, 'Line, level, plumb and alignment checked'),
    (4, 'Mortar mix and joint thickness controlled as specified'),
    (5, 'Door and window openings verified'),
    (6, 'Lintel and sill levels checked'),
    (7, 'Electrical boxes, conduits and plumbing openings coordinated'),
    (8, 'Wall-to-column junction treatment provided as specified'),
    (9, 'Chasing and cutting controlled to avoid structural damage'),
    (10, 'Masonry curing completed as specified')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'Concealed Electrical & Plumbing Work', 6, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Latest coordinated service drawings available'),
    (2, 'Conduit routes and junction boxes checked'),
    (3, 'Wire/conduit sizes and material specifications verified'),
    (4, 'Switch and socket box positions and heights checked'),
    (5, 'Water supply and drainage pipe routes checked'),
    (6, 'Pipe sizes, slopes and supports verified'),
    (7, 'Pressure/leak tests completed before concealment'),
    (8, 'Drainage flow tests completed before concealment'),
    (9, 'Service sleeves and penetrations sealed as specified'),
    (10, 'Photographs of concealed services recorded before closing')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'Plastering & Surface Preparation', 7, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Background cleaned and prepared'),
    (2, 'Required hacking/key and bonding treatment completed'),
    (3, 'Mesh provided at specified junctions and dissimilar materials'),
    (4, 'Plaster mix and thickness checked as specified'),
    (5, 'Internal and external line, level, plumb and corners checked'),
    (6, 'Door/window jambs and openings checked'),
    (7, 'Chases and service repairs completed before plaster'),
    (8, 'Surface finish and hollowness inspected'),
    (9, 'Curing completed as specified')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'Waterproofing & Wet Areas', 8, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Substrate cleaned and prepared'),
    (2, 'Required slope and drainage outlets formed'),
    (3, 'Corners, joints, pipe penetrations and outlets treated'),
    (4, 'Approved waterproofing system and materials verified'),
    (5, 'Application carried out as per manufacturer specification'),
    (6, 'Required coats, thickness and curing recorded'),
    (7, 'Protection screed/covering completed where specified'),
    (8, 'Pond/flood test completed for specified duration'),
    (9, 'Leakage inspection completed in adjoining areas and below'),
    (10, 'Waterproofing approval recorded before tiling/covering')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'Flooring, Wall Tiles & Stone Work', 9, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Approved material, size, shade and batch verified'),
    (2, 'Substrate level and readiness checked'),
    (3, 'Layout, starting line and pattern approved'),
    (4, 'Adhesive/mortar and application method as specified'),
    (5, 'Tile alignment, level, joint width and lippage checked'),
    (6, 'Floor slope towards drains verified in wet areas'),
    (7, 'Skirting, thresholds and edge trims completed'),
    (8, 'Hollow tiles and damaged pieces checked'),
    (9, 'Grouting and sealant completed'),
    (10, 'Finished flooring protected from damage')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'Doors, Windows, Glazing & Metal Work', 10, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Opening dimensions checked before fabrication/installation'),
    (2, 'Frame material, size and finish verified'),
    (3, 'Frame line, level, plumb and fixing checked'),
    (4, 'Shutters, hardware and locking operation checked'),
    (5, 'Glass type and thickness verified as specified'),
    (6, 'Weather sealing and water tightness checked'),
    (7, 'MS/SS railing dimensions, welds and finish inspected'),
    (8, 'Balcony, stair and terrace guardrails checked for safety and approved details'),
    (9, 'Fabricated items protected from corrosion and damage')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'Ceiling, Joinery & Interior Works', 11, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Ceiling levels and layout checked'),
    (2, 'Ceiling framework supports and access panels checked'),
    (3, 'Lighting, fan, AC and service openings coordinated'),
    (4, 'Joinery dimensions and shop drawings approved'),
    (5, 'Board, laminate, veneer and hardware specifications verified'),
    (6, 'Cabinet alignment, fixing and operation checked'),
    (7, 'Countertop, sink and appliance cut-outs coordinated'),
    (8, 'Sealants, edge finishing and final polish inspected')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'Painting & Finishing', 12, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Surface dry, clean and prepared'),
    (2, 'Cracks and surface defects repaired'),
    (3, 'Putty and sanding completed to required finish'),
    (4, 'Primer type and application checked'),
    (5, 'Approved paint brand, product and shade verified'),
    (6, 'Sample/mock-up approved where required'),
    (7, 'Coats and coverage completed as specified'),
    (8, 'Internal, external and ceiling finishes inspected'),
    (9, 'Protection of floors, fixtures and hardware maintained'),
    (10, 'Touch-ups and final finish inspection completed')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'External Works & Site Development', 13, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Compound wall and gate alignment checked'),
    (2, 'Driveway and paving levels/slope checked'),
    (3, 'Stormwater drainage and rainwater disposal verified'),
    (4, 'External water and electrical services tested'),
    (5, 'Septic tank/STP/soak pit completed and inspected where applicable'),
    (6, 'Landscaping and site grading completed as specified'),
    (7, 'External lighting and access provisions tested')
) AS v (position, title);

WITH t AS (
    INSERT INTO checklist_template (id, stage, name, position, default_enabled)
    VALUES (gen_random_uuid(), 'CONSTRUCTION', 'Testing, Snagging & Handover', 14, false)
    RETURNING id
)
INSERT INTO template_item (id, template_id, title, position)
SELECT gen_random_uuid(), t.id, v.title, v.position
FROM t, (VALUES
    (1, 'Electrical circuits, protection devices and earthing tested by competent person'),
    (2, 'All lights, fans, sockets and equipment points tested'),
    (3, 'Water supply, pumps, tanks and fixtures tested'),
    (4, 'Drainage flow and leakage checked'),
    (5, 'Doors, windows, locks and hardware tested'),
    (6, 'Waterproofing and wet-area defects cleared'),
    (7, 'Flooring, tiling, painting and joinery defects cleared'),
    (8, 'All services and equipment manuals collected'),
    (9, 'As-built drawings and test reports collected'),
    (10, 'Warranties and supplier details handed over'),
    (11, 'Final cleaning and site clearance completed'),
    (12, 'Snag list prepared, assigned and closed'),
    (13, 'Client walkthrough and handover sign-off completed')
) AS v (position, title);
