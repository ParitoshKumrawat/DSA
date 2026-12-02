# Write your MySQL query statement below
select patient_id, patient_name, conditions
from Patients
where regexp_like(
    conditions,
    '(^| )DIAB1(|$)',
    'c'
)