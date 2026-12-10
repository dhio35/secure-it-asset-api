INSERT INTO IT_ASSET (
    ASSET_CODE,
    ASSET_NAME,
    CATEGORY,
    BRAND,
    SERIAL_NUMBER,
    LOCATION,
    STATUS
) VALUES (
    'AST-001',
    'Application Server',
    'SERVER',
    'Dell',
    'SN-SRV-001',
    'Data Center Jakarta',
    'UP'
);

INSERT INTO IT_ASSET (
    ASSET_CODE,
    ASSET_NAME,
    CATEGORY,
    BRAND,
    SERIAL_NUMBER,
    LOCATION,
    STATUS
) VALUES (
    'AST-002',
    'Core Network Switch',
    'NETWORK',
    'Cisco',
    'SN-NET-002',
    'Network Room',
    'UP'
);

INSERT INTO IT_ASSET (
    ASSET_CODE,
    ASSET_NAME,
    CATEGORY,
    BRAND,
    SERIAL_NUMBER,
    LOCATION,
    STATUS
) VALUES (
    'AST-003',
    'Security Monitoring Server',
    'SERVER',
    'HPE',
    'SN-SEC-003',
    'Security Operations Center',
    'DOWN'
);

COMMIT;
