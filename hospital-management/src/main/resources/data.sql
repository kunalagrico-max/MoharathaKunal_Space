insert into patient(birth_date,email,gender,name)
values('2002-5-10','mrini123@mail','male','mrinal'),
('1997-3-06','kunal123@mail','male','kunal'),
('2001-1-27','anya234@mail','female','anya'),
('1993-9-23','amlan12@mail','male','dudu'),
('1997-3-06','sonalisa@mail','female','poka');

 insert into doctor(name,specialization,email)
values('Dr Rakesh','Cardiology','rakesh@mail'),
('Dr Sneha','Dermatology','sneha@mail'),
('Dr Arjun','Orthopedic','arjun@mail');

insert into appointment(appointment_time,reason,doctor_id,patient_id)
values('2025-07-01 10:30:00','General Checkup',1,2),
('2025-07-02 10:30:00','Skin Rash',2,2),
('2025-07-07 10:30:00','Knee pain',3,3);
