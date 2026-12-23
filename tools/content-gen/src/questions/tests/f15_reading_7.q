// Full test 15 — Part 7 (29 single-passage + 25 multiple-passage questions). TEST usage.
@f15_p7_01 p=7 d=2 t=office u=TEST
# notice | Notice
Kitchen Reminder

Please remember to remove your food from the refrigerator by Friday afternoon each week. The refrigerator will be cleaned every Friday at 5 P.M., and any items left inside will be thrown away. Containers should be labeled with your name. Thank you!
? What is the purpose of the notice? | reading.purpose |
* To remind staff of a cleaning schedule
- To announce a new refrigerator
- To invite staff to a lunch
- To introduce a new kitchen
= Nhắc lịch dọn tủ lạnh.
? What will happen to items left in the refrigerator on Friday? | reading.detail |
* They will be thrown away.
- They will be labeled.
- They will be moved to another kitchen.
- They will be returned to their owners.
= Bị bỏ đi.

@f15_p7_02 p=7 d=3 t=retail u=TEST
# text_message | Text message chain
Lena Hart [4:02 P.M.]: Hi Paul. A customer wants the blue armchair in the window, but it has a small scratch on one leg.
Paul Weiss [4:04 P.M.]: Can you offer her 15% off?
Lena Hart [4:05 P.M.]: I did. She'd rather have a new one.
Paul Weiss [4:06 P.M.]: The warehouse has two. I'll arrange delivery for Monday.
Lena Hart [4:07 P.M.]: Great, I'll let her know.
? What problem does Ms. Hart mention? | reading.problem |
* A display item is damaged.
- A customer is unhappy with a delivery.
- An armchair is out of stock.
- A price tag is wrong.
= Ghế trưng bày bị trầy.
? At 4:05 P.M., what does Ms. Hart most likely mean when she writes, "She'd rather have a new one"? | reading.implied_meaning | implied_meaning
* The customer did not accept the discount.
- The customer wants a different color.
- The customer wants to return a chair.
- The customer will come back later.
= Khách không nhận giảm giá, muốn ghế mới.

@f15_p7_03 p=7 d=2 t=events u=TEST
# advertisement | Advertisement
Oakdale Farmers' Market — Now Open on Wednesdays!

In addition to Saturdays, the Oakdale Farmers' Market will now be open every Wednesday from 3 P.M. to 7 P.M. at Central Park. Shop for fresh fruit, vegetables, cheese, and baked goods from more than 40 local farms. Live music every week. Free parking at the Elm Street garage.
? What is being announced? | reading.main_idea |
* An additional market day
- A new park
- A music festival
- A cooking class
= Chợ mở thêm vào thứ Tư.
? What is mentioned about parking? | reading.detail |
* It is free in a garage.
- It is limited on Wednesdays.
- It costs $5.
- It is available in the park.
= Miễn phí ở bãi Elm Street.

@f15_p7_04 p=7 d=3 t=finance u=TEST
# email | To: All Employees | From: Payroll Department | Date: December 2 | Subject: Year-end payment schedule
Dear Employees,

Because of the holidays, December salaries will be paid on December 20 instead of December 31. Please check that your bank details in the HR portal are correct by December 10.

Year-end bonuses will be paid separately on January 15. If you have any questions, contact the payroll office at extension 2210.

Payroll Department
? Why was the e-mail sent? | reading.purpose |
* To announce a change in a payment date
- To introduce a new bank
- To request bonus applications
- To explain a new tax rule
= Lương tháng 12 trả sớm.
? What are employees asked to do by December 10? | reading.request |
* Confirm their banking information
- Submit timesheets
- Apply for a bonus
- Call the payroll office
= Kiểm tra thông tin ngân hàng.

@f15_p7_05 p=7 d=3 t=travel u=TEST
# letter | Letter
Dear Ms. Grant,

Thank you for booking your stay at the Lakeview Lodge from August 14 to 17. — [1] — Your room has a private balcony overlooking the lake.

Check-in begins at 3 P.M. If you plan to arrive after 9 P.M., please let us know in advance. — [2] —

During your stay, you can enjoy free use of our kayaks and bicycles. — [3] — Our restaurant also offers a special dinner menu featuring local fish every Friday. — [4] —

We look forward to welcoming you.

Sincerely,
Front Desk, Lakeview Lodge
? What is the purpose of the letter? | reading.purpose |
* To confirm a reservation
- To request a payment
- To advertise a new restaurant
- To change a room
= Xác nhận đặt phòng.
? What is offered to guests for free? | reading.detail |
* Use of bicycles
- A Friday dinner
- Airport transportation
- A room upgrade
= Dùng miễn phí thuyền kayak và xe đạp.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Life jackets are provided and must be worn at all times on the water." | reading.sentence_insertion | sentence_insert
* [3]
- [1]
- [2]
- [4]
= Liên quan đến thuyền kayak ngay trước [3].

@f15_p7_06 p=7 d=3 t=health u=TEST
# article | Health Watch
Walking Groups Gain Popularity

Walking groups are becoming more popular in Bridgeton. The city's parks department now runs eight free walking groups each week, up from three last year.

The groups meet at different parks and walk for about an hour at an easy pace. "Many participants say they enjoy the social side as much as the exercise," said program director Amy Holt.

Residents of all ages are welcome. No registration is required, but walkers should wear comfortable shoes and bring water. A full schedule is available on the city's website.
? What is the article mainly about? | reading.main_idea |
* A popular exercise program
- A new city park
- A running competition
- A shoe store
= Nhóm đi bộ ngày càng phổ biến.
? How many walking groups were there last year? | reading.detail |
* Three
- Five
- Eight
- Ten
= Ba nhóm năm ngoái.
? What are participants advised to bring? | reading.request |
* Water
- A registration form
- A small fee
- A map
= Mang nước và giày thoải mái.

@f15_p7_07 p=7 d=3 t=shipping u=TEST
# form | Delivery Notice
Quickline Couriers — Sorry We Missed You
Date: Tuesday, March 11 | Time: 2:40 P.M.
To: Ms. Ruth Ellis, 18 Harper Road
We tried to deliver a package that requires a signature.
Next attempt: Wednesday, March 12, between 9 A.M. and 1 P.M.
You may also pick up the package at our Main Street office after 5 P.M. today. Please bring this notice and photo identification.
? Why was the package not delivered? | reading.reason |
* No one was available to sign for it.
- The address was incorrect.
- The package was damaged.
- The office was closed.
= Cần chữ ký nhưng không có người nhận.
? When will the courier try again? | reading.detail |
* On Wednesday morning
- On Tuesday evening
- On Thursday afternoon
- Next week
= Thứ Tư 9 giờ–13 giờ.
? What must Ms. Ellis bring to the office? | reading.request |
* A form of identification
- A payment receipt
- The package
- A letter from her employer
= Phiếu báo và giấy tờ có ảnh.

@f15_p7_08 p=7 d=4 t=office u=TEST
# text_message | Online chat discussion
Ivy Chen [10:15 A.M.]: Has anyone booked the boardroom for the client visit on Thursday?
Raj Patel [10:16 A.M.]: I tried, but the sales team has it all day.
Ivy Chen [10:17 A.M.]: The clients are coming from Tokyo. We need somewhere nice.
Omar Diaz [10:19 A.M.]: The new meeting room on the 12th floor just opened. It has a great view of the harbor.
Ivy Chen [10:20 A.M.]: Perfect. Raj, can you reserve it for 2 P.M.?
Raj Patel [10:21 A.M.]: Done. I'll also order coffee and pastries.
? What is the problem? | reading.problem |
* A room is not available.
- A client canceled a visit.
- A flight was delayed.
- A meeting room is too small.
= Phòng họp lớn đã được đặt cả ngày.
? At 10:17 A.M., what does Ms. Chen most likely mean when she writes, "We need somewhere nice"? | reading.implied_meaning | implied_meaning
* She wants to make a good impression on the clients.
- She wants to hold the meeting outside.
- She does not like the boardroom.
- She thinks the clients will be late.
= Muốn gây ấn tượng tốt với khách.
? What is mentioned about the room on the 12th floor? | reading.detail |
* It is new.
- It is the largest room.
- It is near the sales team.
- It has video equipment.
= Vừa mới mở.
? What will Mr. Patel do? | reading.next_action |
* Order refreshments
- Call the clients
- Prepare a presentation
- Meet the clients at the airport
= Đặt cà phê và bánh.

@f15_p7_09 p=7 d=4 t=manufacturing u=TEST
# article | Industry News
Carver Tools Opens Training Center

SPRINGFIELD (June 12) — Carver Tools, a maker of power tools, has opened a new training center next to its factory on Route 30. — [1] — The center will offer free courses on tool safety and repair for local workers and students.

"There is a shortage of skilled workers in our area," said company president Ellen Carver. — [2] — "We want to help train the next generation." The company has partnered with Springfield Technical College to design the courses.

The first courses begin in September. — [3] — Each course lasts eight weeks and meets two evenings a week. — [4] — Registration opens on July 1 on the company's website.
? What is the article mainly about? | reading.main_idea |
* A company's new training facility
- The opening of a factory
- A new power tool
- A college graduation
= Trung tâm đào tạo mới.
? According to Ms. Carver, why was the center opened? | reading.reason |
* There are not enough skilled workers.
- The factory needs more space.
- Sales have increased.
- The college asked for help.
= Thiếu lao động lành nghề.
? How often do the courses meet? | reading.detail |
* Twice a week
- Once a week
- Every day
- Once a month
= Hai buổi tối mỗi tuần.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Students who complete a course will receive a certificate from the college." | reading.sentence_insertion | sentence_insert
* [4]
- [1]
- [2]
- [3]
= Nói về khóa học, sau câu mô tả độ dài khóa.

@f15_p7_10 p=7 d=4 t=housing u=TEST
# notice | Notice
To All Residents of Maple Gardens:

The building's water will be shut off on Tuesday, September 9, from 10 A.M. to 2 P.M. so that the main pipes can be replaced. We recommend storing some water in advance for drinking and cooking.

The laundry room will also be closed that day. It will reopen on Wednesday morning.

We apologize for the inconvenience. This work will improve water pressure throughout the building. If you have any concerns, please contact the management office.

Maple Gardens Management
? Why will the water be shut off? | reading.reason |
* Pipes are being replaced.
- A leak was found.
- The water will be tested.
- The building is being painted.
= Thay đường ống chính.
? What are residents advised to do? | reading.request |
* Store water ahead of time
- Leave the building
- Use the laundry room early
- Call a plumber
= Trữ nước trước.
? What will happen as a result of the work? | reading.detail |
* Water pressure will improve.
- Rent will increase.
- A new laundry room will open.
- Water bills will be lower.
= Áp lực nước sẽ tốt hơn.
? The word "concerns" in paragraph 3 is closest in meaning to | reading.vocab_in_context | | d=4
* worries
- businesses
- interests
- relations
= "If you have any concerns" → lo ngại → worries.

@f15_p7_11 p=7 d=4 t=dining u=TEST
# advertisement | Advertisement
Sakura Sushi — Lunch Delivery
Minimum order: $25
Delivery fee: $4 (free for orders over $60)
Delivery area: within 3 miles of our Main Street restaurant
Order by 11 A.M. for delivery by 12:30 P.M.
Business accounts available: monthly billing for companies that order at least twice a week.
# email | To: orders@sakurasushi.com | From: Dennis Moore | Date: May 6 | Subject: Office lunches
Hello,

Our office is on Pine Avenue, about two miles from your restaurant. We order lunch for our team of twelve every Tuesday and Thursday, and our orders are usually around $120.

We would like to set up an account so that we can receive one bill each month instead of paying every time. What information do you need from us?

Dennis Moore, Office Manager
? What is NOT mentioned about Sakura Sushi's delivery? | reading.not_true |
* It is available on weekends.
- It has a minimum order amount.
- It covers a limited area.
- It has an ordering deadline.
= Không nhắc cuối tuần.
? What is suggested about Mr. Moore's office? | reading.cross_reference |
* It is within the delivery area.
- It is next to the restaurant.
- It has more than fifty employees.
- It orders lunch every day.
= Cách 2 dặm < 3 dặm.
? How much does Mr. Moore's office most likely pay for delivery? | reading.cross_reference |
* Nothing
- $4
- $25
- $60
= Đơn ~120 đô > 60 → miễn phí giao hàng.
? Why is Mr. Moore's office eligible for a business account? | reading.cross_reference |
* It orders twice a week.
- It has twelve employees.
- It orders more than $100.
- It is on Pine Avenue.
= Đặt thứ Ba và thứ Năm → ít nhất hai lần/tuần.
? What does Mr. Moore request? | reading.request |
* Monthly billing
- A discount on sushi
- Earlier delivery
- A new menu
= Một hóa đơn mỗi tháng.
~ minimum order, billing

@f15_p7_12 p=7 d=5 t=technology u=TEST
# web_page | Web page
CloudVault Storage Plans
Personal: 100 GB, $3/month
Family: 1 TB, shared by up to 5 users, $10/month
Business: 5 TB, unlimited users, $25/month
All plans include automatic backup. Pay yearly and get two months free.
# email | To: support@cloudvault.com | From: Hana Kim | Date: February 14 | Subject: Changing plans
Hello,

I currently have the Personal plan, but I'm running out of space because of all the photos I take. My husband and our two children also want to store their files.

I would like to switch to a plan that all four of us can share. If I pay for the year, will the free months apply right away? Also, what will happen to the money I already paid for February?

Hana Kim
? What is included in all plans? | reading.detail |
* Automatic backup
- Unlimited users
- Free months
- 5 TB of storage
= Sao lưu tự động.
? Why does Ms. Kim want to change her plan? | reading.reason |
* She needs more storage space.
- She wants to pay less.
- She is starting a business.
- She has trouble with backups.
= Hết dung lượng vì nhiều ảnh.
? Which plan will Ms. Kim most likely choose? | reading.cross_reference |
* Family
- Personal
- Business
- A free trial
= Bốn người dùng chung → Family (tối đa 5 người).
? How much would Ms. Kim's new plan cost per month before any discount? | reading.cross_reference |
* $10
- $3
- $25
- $5
= Family 10 đô/tháng.
? In the e-mail, the word "apply" in paragraph 2 is closest in meaning to | reading.vocab_in_context | | d=4
* take effect
- request
- spread
- fill out
= "will the free months apply right away?" → có hiệu lực → take effect.
~ storage, backup

@f15_p7_13 p=7 d=5 t=events u=TEST
# notice | Notice
Harbor City Marathon — Volunteer Positions
Water stations (6 A.M.–11 A.M.): hand out water and snacks to runners
Finish line (8 A.M.–1 P.M.): give out medals and blankets
Information booth (5 A.M.–10 A.M.): answer questions and give directions
All volunteers receive a T-shirt and lunch. Volunteers must attend a 30-minute online briefing the week before the race.
# form | Volunteer Sign-Up
Name: Leo Martins
Preferred position: Finish line
Availability: 7 A.M.–2 P.M. on race day
T-shirt size: Large
Comments: I ran this marathon last year and would love to cheer on the runners as they finish.
# email | To: Leo Martins | From: Carla Reyes, Volunteer Coordinator | Date: September 3 | Subject: Your volunteer position
Dear Mr. Martins,

Thank you for signing up. We're happy to confirm you for the position you requested. Your shift supervisor will be Mr. Jin Park.

The online briefing will take place on Tuesday, September 23, at 7 P.M. A link will be sent to you that morning. Please pick up your T-shirt at the volunteer tent when you arrive on race day.

Best regards,
Carla Reyes
? What will all volunteers receive? | reading.detail |
* A meal
- A medal
- A blanket
- A free race entry
= Áo thun và bữa trưa.
? What will Mr. Martins most likely do on race day? | reading.cross_reference |
* Hand out medals
- Give out water
- Answer questions
- Run the marathon
= Vị trí vạch đích → phát huy chương và chăn.
? What is indicated about Mr. Martins? | reading.cross_reference |
* He is available for his entire shift.
- He has volunteered before.
- He will work at the information booth.
- He needs a small T-shirt.
= Rảnh 7–14 giờ, ca 8–13 giờ → đủ cả ca.
? Who is Mr. Park? | reading.detail |
* A supervisor
- A runner
- A coordinator
- A doctor
= Giám sát ca.
? Where will Mr. Martins get his T-shirt? | reading.detail |
* At a tent on race day
- By mail
- At the online briefing
- At the finish line
= Lều tình nguyện viên vào ngày đua.
~ briefing, finish line

@f15_p7_14 p=7 d=5 t=hr u=TEST
# memo | MEMO
To: All Staff
From: Laura Bennett, HR Director
Date: March 3
Subject: Professional development fund

Starting this year, each employee may receive up to $1,000 per year to pay for job-related courses, books, or conference fees. To use the fund, submit a request form to your manager at least two weeks before the activity. After completing the activity, send your receipts to HR within 30 days for reimbursement.
# form | Development Fund Request
Employee: Sam Ortega | Department: Marketing | Manager: Julia Kerr
Activity: Online course, "Data Analysis for Marketers"
Cost: $450
Dates: April 7 – May 30
Date submitted: March 20
# email | To: Sam Ortega | From: Julia Kerr | Date: March 21 | Subject: Your request
Hi Sam,

I've approved your request. The course sounds very useful for our upcoming campaigns. Please remember to keep your receipt.

Also, the Digital Marketing Summit in Chicago is in October. If you'd like to attend, the registration fee is $500. You still have enough left in your fund this year to cover it.

Julia
? What is the purpose of the memo? | reading.purpose |
* To introduce a new employee benefit
- To announce a training course
- To request receipts
- To explain a change in salaries
= Quỹ phát triển chuyên môn mới.
? What is indicated about Mr. Ortega's request? | reading.cross_reference |
* It was submitted more than two weeks in advance.
- It was rejected by his manager.
- It was for a conference.
- It exceeded the yearly limit.
= Nộp 20/3, khóa học bắt đầu 7/4 → hơn hai tuần.
? By when must Mr. Ortega send his receipt to HR? | reading.cross_reference |
* Within 30 days after May 30
- Before April 7
- By March 21
- In October
= Trong 30 ngày sau khi hoàn thành khóa học.
? Why does Ms. Kerr mention the summit? | reading.reason |
* To suggest another activity Mr. Ortega could attend
- To invite him to speak there
- To explain why his request was late
- To ask him to organize it
= Gợi ý tham dự thêm.
? How much would remain in Mr. Ortega's fund after paying for the course and the summit? | reading.cross_reference |
* $50
- $150
- $450
- $550
= 1.000 − 450 (khóa học) − 500 (hội nghị) = 50 đô.
~ reimbursement, fund

@f15_p7_15 p=7 d=5 t=retail u=TEST
# advertisement | Advertisement
Bright Home Appliances — Spring Sale
All refrigerators: 20% off
Washing machines: $100 off any model over $600
Free installation on all purchases over $800
Sale runs April 1–15. Delivery within 5 days.
# email | To: service@brighthome.com | From: Victor Lane | Date: April 12 | Subject: Order #88251
Hello,

On April 5, I bought a washing machine during your spring sale. The original price was $750. The delivery team brought it on April 9, but they did not install it. Your advertisement says installation is free for purchases over $800, so I understand that I may not qualify. However, the salesperson told me installation was included.

Could you please clarify this?

Victor Lane
# email | To: Victor Lane | From: Mia Ross, Bright Home Appliances | Date: April 13 | Subject: RE: Order #88251
Dear Mr. Lane,

Thank you for contacting us. I'm sorry for the confusion. Our salesperson should not have promised free installation for your purchase. However, because of the mistake, we will install your washing machine at no charge.

A technician will contact you to arrange a time this week.

Sincerely,
Mia Ross, Customer Service
? What is suggested about Mr. Lane's purchase? | reading.cross_reference |
* He paid $650 for the washing machine.
- He bought a refrigerator.
- It was delivered late.
- It was bought after the sale ended.
= 750 − 100 = 650 đô.
? Why does Mr. Lane think he may not qualify for free installation? | reading.cross_reference |
* His purchase was under a certain amount.
- He bought the machine online.
- The sale had ended.
- He did not ask for it.
= Dưới 800 đô.
? When was the washing machine delivered? | reading.detail |
* On April 9
- On April 1
- On April 5
- On April 12
= Giao ngày 9/4.
? Why will Mr. Lane receive free installation? | reading.reason |
* An employee gave him wrong information.
- He spent more than $800.
- He is a regular customer.
- The machine was damaged.
= Nhân viên bán hàng hứa sai.
? What will happen this week? | reading.next_action |
* A technician will call Mr. Lane.
- Mr. Lane will receive a refund.
- The machine will be replaced.
- Mr. Lane will visit the store.
= Kỹ thuật viên liên hệ hẹn giờ.
~ qualify, clarify
