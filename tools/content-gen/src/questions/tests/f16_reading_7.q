// Full test 16 — Part 7 (29 single-passage + 25 multiple-passage questions). TEST usage.
@f16_p7_01 p=7 d=2 t=housing u=TEST
# notice | Notice
Elevator Maintenance

The elevator in Building B will be out of service on Wednesday, October 8, from 8 A.M. to 4 P.M. for its yearly safety check. Residents who need help carrying heavy items that day may contact the front desk. We are sorry for any inconvenience.
? What is the purpose of the notice? | reading.purpose |
* To announce that an elevator will not be available
- To introduce a new front desk service
- To report a safety problem
- To ask residents to move
= Thang máy ngừng hoạt động để kiểm tra.
? What can residents do if they need help? | reading.detail |
* Contact the front desk
- Use the elevator in Building A
- Call a moving company
- Wait until Thursday
= Liên hệ quầy lễ tân.

@f16_p7_02 p=7 d=3 t=shipping u=TEST
# text_message | Text message chain
Rosa Mendes [1:12 P.M.]: Hi Ken, the truck with our printer paper just arrived, but there are only 30 boxes. We ordered 50.
Ken Alvarez [1:14 P.M.]: Did the driver give you a delivery slip?
Rosa Mendes [1:15 P.M.]: Yes, it says 50.
Ken Alvarez [1:16 P.M.]: Don't sign it yet.
Rosa Mendes [1:17 P.M.]: OK. I'll ask him to wait while you call the supplier.
? What problem does Ms. Mendes report? | reading.problem |
* A delivery is incomplete.
- A truck is late.
- Some boxes are damaged.
- The wrong product was sent.
= Thiếu 20 thùng.
? At 1:16 P.M., what does Mr. Alvarez most likely mean when he writes, "Don't sign it yet"? | reading.implied_meaning | implied_meaning
* He does not want to accept the delivery as it is.
- He wants to sign the slip himself.
- He thinks the slip is missing.
- He wants the driver to leave.
= Không muốn xác nhận khi hàng chưa đủ.

@f16_p7_03 p=7 d=2 t=events u=TEST
# advertisement | Advertisement
Summer Film Nights at Lakeside Park

Every Friday in July, enjoy a free movie on a giant outdoor screen at Lakeside Park. Films begin at sunset, around 8:30 P.M. Bring a blanket or a lawn chair. Snacks and drinks will be sold by local vendors. In case of rain, the film will be shown at the Lakeside Community Center.
? What is being advertised? | reading.main_idea |
* A series of outdoor movies
- A new movie theater
- A summer camp
- A food festival
= Chiếu phim ngoài trời.
? What will happen if it rains? | reading.detail |
* The event will be moved indoors.
- The event will be canceled.
- Tickets will be refunded.
- The film will start later.
= Chuyển vào trung tâm cộng đồng.

@f16_p7_04 p=7 d=3 t=hr u=TEST
# email | To: Sales Team | From: Peter Novak | Date: May 3 | Subject: Team lunch
Hi everyone,

To thank you for reaching our sales goal for the first quarter, I'd like to take the whole team out for lunch next Friday at Bella Cucina on Main Street. We'll meet in the lobby at 12:15.

Please let me know by Tuesday if you have any food allergies so that I can tell the restaurant.

Peter
? Why is Mr. Novak organizing a lunch? | reading.reason |
* To celebrate a team's success
- To welcome a new employee
- To introduce a new client
- To discuss a sales plan
= Đạt chỉ tiêu quý 1.
? What are team members asked to do by Tuesday? | reading.request |
* Share information about food allergies
- Reserve a table
- Choose a restaurant
- Submit sales reports
= Báo dị ứng thực phẩm.

@f16_p7_05 p=7 d=3 t=retail u=TEST
# web_page | Web page
Brightline Electronics — Returns Policy

Most items may be returned within 30 days of purchase for a full refund. — [1] — Items must be in their original packaging and include all parts.

Opened software and headphones cannot be returned for hygiene and security reasons. — [2] —

To return an item bought online, log in to your account and print a return label. — [3] — You may also return online purchases at any of our stores. — [4] —
? What is the main purpose of the web page? | reading.purpose |
* To explain how to return products
- To advertise new headphones
- To announce a store opening
- To describe a warranty program
= Chính sách đổi trả.
? Which item cannot be returned once opened? | reading.detail |
* Headphones
- Laptops
- Cameras
- Printers
= Tai nghe và phần mềm đã mở.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Refunds for these returns are usually processed within five business days of our receiving the package." | reading.sentence_insertion | sentence_insert
* [3]
- [1]
- [2]
- [4]
= "these returns" = hàng gửi trả qua bưu điện ngay trước [3].

@f16_p7_06 p=7 d=3 t=technology u=TEST
# article | Tech Today
City Libraries Lend Laptops

Residents of Westfield can now borrow laptops from any of the city's five public libraries. The program began last month and has already been very popular.

Library card holders may borrow a laptop for up to two weeks at no cost. Each laptop comes with basic software for writing, spreadsheets, and video calls.

"Many people in our community don't have a computer at home," said head librarian Joyce Bell. "This program helps them apply for jobs and take online classes." The libraries plan to add 100 more laptops next year.
? What is the article mainly about? | reading.main_idea |
* A free laptop-lending program
- A new computer store
- An online class
- The opening of a library
= Cho mượn laptop miễn phí.
? How long can a laptop be borrowed? | reading.detail |
* Up to two weeks
- One day
- One month
- Up to six months
= Tối đa hai tuần.
? According to Ms. Bell, why was the program started? | reading.reason |
* Some residents do not have computers.
- The libraries had extra money.
- Computer prices have increased.
- Students requested it.
= Nhiều người không có máy tính ở nhà.

@f16_p7_07 p=7 d=3 t=finance u=TEST
# invoice | Invoice
Clearwater Plumbing — Invoice #4471
Customer: Diane Foster, 22 Birch Lane
Date of service: March 14
Replace kitchen faucet: $180
Repair bathroom pipe: $95
Service call fee: $40 (waived for returning customers)
Total due: $275
Payment due by April 14. Pay online at clearwaterplumbing.com or by check.
? What service was provided? | reading.detail |
* Plumbing repairs
- House cleaning
- Electrical work
- Painting
= Sửa ống nước.
? What is suggested about Ms. Foster? | reading.inference |
* She has used Clearwater Plumbing before.
- She paid by check.
- She lives in an apartment.
- She paid a service call fee.
= Phí 40 đô được miễn → khách quen (180+95=275).
? When must the invoice be paid? | reading.detail |
* By April 14
- On March 14
- By March 31
- Within a week
= Hạn 14/4.

@f16_p7_08 p=7 d=4 t=events u=TEST
# text_message | Online chat discussion
Hannah Brooks [3:01 P.M.]: The caterer just called. They can't deliver the food for Thursday's awards dinner until 7 P.M.
Luis Ortega [3:02 P.M.]: But the guests arrive at 6:30.
Hannah Brooks [3:03 P.M.]: I know. They have a staff shortage that day.
Wei Zhang [3:05 P.M.]: My cousin runs a catering company. I could ask if they're free.
Hannah Brooks [3:06 P.M.]: Please do. We need dinner for 80 people.
Wei Zhang [3:15 P.M.]: Good news. They can do it, and they'll arrive at 5.
? What problem does Ms. Brooks report? | reading.problem |
* A food delivery will be late.
- A venue is not available.
- Some guests canceled.
- An award has not arrived.
= Đồ ăn giao trễ.
? At 3:02 P.M., what does Mr. Ortega most likely mean when he writes, "But the guests arrive at 6:30"? | reading.implied_meaning | implied_meaning
* The delivery time is too late.
- The event should start earlier.
- He will greet the guests himself.
- The guests should arrive later.
= Giờ giao không kịp.
? Why is the caterer unable to deliver on time? | reading.reason |
* It does not have enough workers.
- Its truck is broken.
- It has another big order.
- It is closed on Thursdays.
= Thiếu nhân viên.
? What is indicated about Mr. Zhang's cousin's company? | reading.detail |
* It can arrive before the guests.
- It charges less than the first caterer.
- It only serves small groups.
- It will deliver at 7 P.M.
= Đến lúc 5 giờ.

@f16_p7_09 p=7 d=4 t=health u=TEST
# article | Community News
New Clinic Opens in Harbor District

HARBOR DISTRICT (August 3) — The Harbor Family Clinic opened its doors on Monday, offering medical care to residents of one of the city's fastest-growing neighborhoods. — [1] —

The clinic has six doctors and offers general checkups, children's care, and vaccinations. — [2] — It is open on weekdays from 8 A.M. to 7 P.M. and on Saturday mornings.

"Until now, people here had to travel almost an hour to see a doctor," said clinic director Samuel Park. — [3] — Appointments can be made by phone or through the clinic's app. — [4] — Walk-in patients are also welcome, though waiting times may be longer.
? What is the article mainly about? | reading.main_idea |
* The opening of a medical facility
- A new hospital program
- A change in health insurance
- A shortage of doctors
= Phòng khám mới mở.
? What is NOT mentioned as a service of the clinic? | reading.not_true |
* Dental care
- General checkups
- Children's care
- Vaccinations
= Không nhắc nha khoa.
? What did Mr. Park say about the area? | reading.detail |
* Residents had to travel far to see a doctor.
- It has too many clinics.
- It is losing population.
- Its roads are often busy.
= Phải đi gần một giờ.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "A pharmacy on the ground floor will open next month." | reading.sentence_insertion | sentence_insert
* [2]
- [1]
- [3]
- [4]
= Liệt kê dịch vụ của phòng khám → [2].

@f16_p7_10 p=7 d=4 t=office u=TEST
# memo | MEMO
To: All Staff
From: Building Management
Date: January 20
Subject: Heating system upgrade

Over the next two weekends, a new heating system will be installed in our building. Workers will be on every floor between 7 A.M. and 6 P.M. on Saturdays and Sundays.

Staff who plan to work on these weekends should use the side entrance on Pine Street, as the main lobby will be blocked by equipment.

The new system is expected to cut energy costs by about 20 percent. We appreciate your patience during this project.
? What is the purpose of the memo? | reading.purpose |
* To inform staff about building work
- To announce new working hours
- To request volunteers
- To explain a price increase
= Thông báo lắp hệ thống sưởi.
? When will the work take place? | reading.detail |
* On weekends
- On weekday evenings
- During a holiday
- In the summer
= Hai cuối tuần.
? What are weekend workers asked to do? | reading.request |
* Use a different entrance
- Work from home
- Park on Pine Street
- Sign in at the lobby
= Đi cửa hông.
? The word "cut" in paragraph 3 is closest in meaning to | reading.vocab_in_context | | d=4
* lower
- divide
- remove
- shape
= "cut energy costs" → giảm → lower.

@f16_p7_11 p=7 d=4 t=travel u=TEST
# schedule | Schedule
Island Ferry Timetable — Weekdays
Departs Port Lane | Arrives Seal Island
6:45 A.M. | 7:30 A.M.
9:15 A.M. | 10:00 A.M.
12:30 P.M. | 1:15 P.M.
4:00 P.M. | 4:45 P.M.
Note: Bicycles may be brought on board for $3. Cars are allowed only on the 9:15 and 4:00 sailings.
# email | To: Island Ferry Services | From: Grace Lee | Date: June 2 | Subject: Trip on Tuesday
Hello,

I am planning to visit Seal Island next Tuesday with my car. I have an appointment on the island at 11 A.M., so I need to arrive before then.

Could you tell me whether I need to reserve a space for my car in advance? Also, is there a discount for travelers over 65?

Grace Lee
? What is indicated about the ferry? | reading.detail |
* Bicycles can be brought for a fee.
- It runs every hour.
- It does not operate on weekdays.
- Cars travel for free.
= Xe đạp 3 đô.
? Which ferry will Ms. Lee most likely take? | reading.cross_reference |
* The 9:15 A.M. ferry
- The 6:45 A.M. ferry
- The 12:30 P.M. ferry
- The 4:00 P.M. ferry
= Mang xe hơi + đến trước 11 giờ → chuyến 9:15.
? What time will Ms. Lee most likely arrive on Seal Island? | reading.cross_reference |
* 10:00 A.M.
- 7:30 A.M.
- 11:00 A.M.
- 1:15 P.M.
= Chuyến 9:15 đến lúc 10:00.
? Why is Ms. Lee going to Seal Island? | reading.reason |
* To attend an appointment
- To go on vacation
- To visit a friend
- To buy a car
= Có cuộc hẹn lúc 11 giờ.
? What does Ms. Lee ask about? | reading.request |
* A discount for older travelers
- Bicycle rental
- A refund policy
- Parking on the island
= Giảm giá cho người trên 65.
~ timetable, sailing

@f16_p7_12 p=7 d=5 t=hr u=TEST
# job_posting | Job Posting
Fairview Hotel — Front Desk Supervisor
Full-time position. Responsibilities include training front desk staff, handling guest complaints, and preparing weekly schedules.
Requirements: at least three years of hotel experience, including one year in a supervisory role; ability to work evenings and weekends.
Fluency in a second language is preferred.
Apply by sending a résumé to jobs@fairviewhotel.com by July 15.
# email | To: jobs@fairviewhotel.com | From: Marta Silva | Date: July 10 | Subject: Front Desk Supervisor
Dear Hiring Manager,

I am writing to apply for the front desk supervisor position. I have worked at the Grand Bay Hotel for four years, first as a receptionist and, for the past eighteen months, as assistant manager of the front desk team.

In my current position, I train new employees and create staff schedules. I also speak Portuguese and Spanish, which has been helpful with our international guests.

I am available for an interview at your convenience. My résumé is attached.

Marta Silva
? What is one responsibility of the advertised position? | reading.detail |
* Preparing schedules
- Managing the hotel restaurant
- Booking group tours
- Cleaning guest rooms
= Lập lịch hàng tuần.
? What is suggested about Ms. Silva? | reading.cross_reference |
* She meets the experience requirement.
- She has never supervised other workers.
- She applied after the deadline.
- She works at the Fairview Hotel.
= 4 năm kinh nghiệm, 18 tháng quản lý → đủ.
? What qualification does Ms. Silva have that is preferred but not required? | reading.cross_reference |
* Knowledge of other languages
- A university degree
- Experience in sales
- Computer skills
= Biết ngôn ngữ thứ hai là ưu tiên.
? How long has Ms. Silva worked at the Grand Bay Hotel? | reading.detail |
* Four years
- Eighteen months
- Three years
- One year
= Bốn năm.
? In the e-mail, the word "position" in paragraph 2 is closest in meaning to | reading.vocab_in_context | | d=4
* job
- location
- opinion
- posture
= "current position" → công việc hiện tại → job.
~ supervisor, fluency

@f16_p7_13 p=7 d=5 t=dining u=TEST
# menu | Menu
Olive Grove Catering — Lunch Packages (minimum 10 people)
Basic: sandwiches, salad, cookies — $12 per person
Classic: sandwiches, salad, soup, fruit — $16 per person
Deluxe: hot main dish, salad, soup, dessert — $22 per person
Drinks: $2 per person. Free delivery for orders of $300 or more.
# email | To: orders@olivegrove.com | From: Kevin Shah | Date: March 3 | Subject: Lunch order
Hello,

I'd like to order lunch for a training session at our office on March 10. There will be 15 people. We'd like a package that includes soup, but our budget doesn't allow for a hot main dish. Please add drinks for everyone.

Our office is at 80 Harbor Road, and lunch should arrive by 12:00 noon.

Kevin Shah, Office Coordinator
# email | To: Kevin Shah | From: Olive Grove Catering | Date: March 4 | Subject: RE: Lunch order
Dear Mr. Shah,

Thank you for your order. It has been confirmed for March 10, with delivery at 11:45 A.M.

Please note that because your total is below $300, a delivery fee of $15 will be added. Also, one of our sandwiches contains nuts. If anyone in your group has an allergy, please let us know by March 8.

Olive Grove Catering
? What is the purpose of Mr. Shah's e-mail? | reading.purpose |
* To place a food order
- To complain about a delivery
- To ask for a menu
- To book a training room
= Đặt suất ăn trưa.
? Which package did Mr. Shah most likely order? | reading.cross_reference |
* Classic
- Basic
- Deluxe
- A custom package
= Có súp, không món nóng → Classic.
? How much will Mr. Shah's order cost before the delivery fee? | reading.cross_reference |
* $270
- $240
- $300
- $330
= 15 × (16 + 2) = 270 đô.
? Why will a delivery fee be charged? | reading.cross_reference |
* The order total is less than $300.
- The office is far away.
- The order is for fewer than 10 people.
- Delivery is before noon.
= Dưới 300 đô.
? What is Mr. Shah asked to do by March 8? | reading.request |
* Report any allergies
- Pay for the order
- Confirm the number of people
- Choose a delivery time
= Báo dị ứng.
~ package, budget

@f16_p7_14 p=7 d=5 t=real_estate u=TEST
# advertisement | Advertisement
Office Space for Rent — Riverside Business Park
Unit 1: 80 m², ground floor, $1,600/month
Unit 2: 120 m², second floor, $2,100/month
Unit 3: 150 m², second floor, includes meeting room, $2,700/month
Unit 4: 200 m², third floor, includes meeting room and kitchen, $3,500/month
All units include free parking. Leases start at one year.
# email | To: Riverside Business Park | From: Andrea Wolff | Date: September 5 | Subject: Office space
Hello,

My accounting firm is looking for a new office. We have twelve employees and need at least 140 square meters. A meeting room is essential, since we meet with clients every day. Our budget is $3,000 per month.

Could I visit next week? I am free on Tuesday or Thursday afternoon.

Andrea Wolff
# email | To: Andrea Wolff | From: Tom Hale, Riverside Business Park | Date: September 6 | Subject: RE: Office space
Dear Ms. Wolff,

Thank you for your interest. Based on your needs, I think one unit will suit you well. I can show it to you on Thursday at 2 P.M.

Please note that we are currently offering the first month free on any lease of two years or more.

Best regards,
Tom Hale
? What is indicated about all units? | reading.detail |
* They come with free parking.
- They have a kitchen.
- They are on the second floor.
- They can be rented by the month.
= Đỗ xe miễn phí.
? Which unit will Mr. Hale most likely show Ms. Wolff? | reading.cross_reference |
* Unit 3
- Unit 1
- Unit 2
- Unit 4
= ≥140 m², có phòng họp, ≤3.000 đô → Unit 3.
? What does Ms. Wolff say about her company? | reading.detail |
* It meets with clients every day.
- It is opening a second office.
- It has twenty employees.
- It needs a kitchen.
= Gặp khách hàng hàng ngày.
? When will Ms. Wolff most likely visit the business park? | reading.cross_reference |
* On Thursday afternoon
- On Tuesday afternoon
- On Thursday morning
- On Monday
= Thứ Năm 2 giờ chiều.
? In the second e-mail, the word "suit" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4
* meet the needs of
- dress
- sue
- follow
= "suit you well" → phù hợp → meet the needs of.
~ unit, lease

@f16_p7_15 p=7 d=5 t=marketing u=TEST
# notice | Notice
Westbrook Photography Contest
Theme: "Our City at Work"
Open to all residents of Westbrook. Each person may submit up to three photos.
Deadline: November 30
Prizes: First place $500, second place $250, third place $100.
Winning photos will be displayed at City Hall in January.
# form | Contest Entry Form
Name: Daniel Kim
Number of photos: 3
Titles: "Morning Bakery," "Bridge Repair," "Night Shift Nurse"
Date submitted: November 28
I agree that my photos may be used in city publications.
# email | To: Daniel Kim | From: Westbrook Arts Council | Date: December 20 | Subject: Contest results
Dear Mr. Kim,

Congratulations! Your photo "Bridge Repair" has won second place in the Westbrook Photography Contest. The judges especially liked how it showed teamwork.

Please join us at the award ceremony at City Hall on January 9 at 6 P.M., where you will receive your prize. Your photo will also appear on the cover of the city's spring newsletter.

Westbrook Arts Council
? What is the theme of the contest? | reading.detail |
* People working in the city
- Nature in the city
- Historic buildings
- City festivals
= "Our City at Work".
? What is indicated about Mr. Kim's entry? | reading.cross_reference |
* It included the maximum number of photos.
- It was submitted after the deadline.
- It included one photo.
- It was rejected.
= Gửi 3 ảnh = tối đa.
? How much will Mr. Kim receive? | reading.cross_reference |
* $250
- $500
- $100
- $350
= Giải nhì 250 đô.
? Why could the city use Mr. Kim's photo in its newsletter? | reading.cross_reference |
* He gave permission on his entry form.
- He works for the city.
- He won first place.
- He paid an entry fee.
= Đã đồng ý trên phiếu dự thi.
? What did the judges like about the winning photo? | reading.detail |
* It showed people working together.
- It was taken at night.
- It showed a famous building.
- It used bright colors.
= Thể hiện tinh thần đồng đội.
~ submit, ceremony
