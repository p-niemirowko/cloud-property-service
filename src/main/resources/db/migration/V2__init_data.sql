INSERT INTO property (
    id,
    title,
    description,
    fixed_price,
    owner_id,
    city,
    zip_code,
    street_name,
    street_number,
    apartment_number
)
VALUES
    (
        'aaaaaaa1-aaaa-aaaa-aaaa-aaaaaaaaaaaa',
        'Nowoczesne mieszkanie w centrum',
        '2 pokoje, balkon, blisko metra',
        450000,
        '22222222-2222-2222-2222-222222222222',
        'Warszawa',
        '00-001',
        'Marszałkowska',
        '10',
        '12'
    ),

    (
        'bbbbbbb2-bbbb-bbbb-bbbb-bbbbbbbbbbbb',
        'Dom z ogrodem',
        'Duży ogród, garaż, spokojna okolica',
        950000,
        '33333333-3333-3333-3333-333333333333',
        'Kraków',
        '30-001',
        'Lipowa',
        '5',
        NULL
    ),

    (
        'ccccccc3-cccc-cccc-cccc-cccccccccccc',
        'Apartament premium',
        'Widok na morze, 120m2, wysoki standard',
        1250000,
        '11111111-1111-1111-1111-111111111111',
        'Gdańsk',
        '80-001',
        'Długa',
        '20',
        '7'
    );