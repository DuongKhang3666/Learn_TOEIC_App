// Full test 1 — Part 7 (29 single-passage + 25 multiple-passage questions). TEST usage.
@f1_p7_01 p=7 d=2 t=office u=TEST
# notice | Notice
Kitchen Cleaning Schedule

To keep our shared kitchen clean, the refrigerator will be emptied every Friday at 4 P.M. Any food left inside will be thrown away. Please label your containers with your name and the date. Thank you for your cooperation.

— Office Management
? What is the purpose of the notice? | reading.purpose |
* To explain a kitchen rule
- To announce a new refrigerator
- To invite staff to a lunch
- To request cleaning volunteers
= Thông báo quy định dọn tủ lạnh.
? What are employees asked to do? | reading.request |
* Mark their food containers
- Clean the kitchen on Fridays
- Bring their own lunch
- Leave food for coworkers
= "Please label your containers with your name and the date".
~ label, container

@f1_p7_02 p=7 d=2 t=retail u=TEST
# text_message | Text message chain
Nora Blake [2:05 P.M.]: Hi Sam, a customer wants the blue armchair from our window display. Do we have another one in the warehouse?
Sam Diaz [2:07 P.M.]: Let me check.
Sam Diaz [2:12 P.M.]: Yes, there's one left. I can bring it over tomorrow morning.
Nora Blake [2:13 P.M.]: Perfect. She'd like it delivered to her home on Saturday.
? Where most likely does Ms. Blake work? | reading.inference |
* At a furniture store
- At a delivery company
- At a design school
- At a hotel
= Khách muốn mua ghế bành ở tủ trưng bày → cửa hàng nội thất.
? At 2:07 P.M., what does Mr. Diaz mean when he writes, "Let me check"? | reading.implied_meaning |
* He will see if an item is available.
- He will review a customer's order.
- He will confirm a delivery address.
- He will look at the window display.
= Trả lời câu hỏi "còn cái khác trong kho không?" → anh sẽ kiểm tra hàng tồn.
~ armchair, warehouse

@f1_p7_03 p=7 d=2 t=events u=TEST
# advertisement | Advertisement
Harborview Summer Concert Series

Enjoy live music every Thursday evening in July at Harborview Park! Concerts start at 7 P.M. and are free to the public. Food trucks will be on site, and visitors are welcome to bring blankets and chairs. In case of rain, concerts will move to the Harborview Community Hall.
? What is indicated about the concerts? | reading.detail |
* There is no charge to attend.
- They take place every weekend.
- They start in the afternoon.
- Food must be ordered in advance.
= "free to the public".
? What will happen if it rains? | reading.detail |
* The event will be held indoors.
- The concert will be canceled.
- Tickets will be refunded.
- The start time will change.
= "concerts will move to the Harborview Community Hall".
~ on site, in case of

@f1_p7_04 p=7 d=3 t=hr u=TEST
# job_posting | Job Posting
Customer Service Representative — Pinnacle Telecom

Pinnacle Telecom is seeking a full-time customer service representative for its downtown call center. Responsibilities include answering customer questions by phone and e-mail, solving billing problems, and recording customer feedback.

Requirements:
• At least one year of customer service experience
• Excellent communication skills
• Ability to work some evening shifts

Fluency in Spanish is a plus. To apply, send your résumé to jobs@pinnacletel.com by March 15.
? What is NOT mentioned as a responsibility of the job? | reading.not_true |
* Selling new phone plans
- Answering questions by e-mail
- Solving billing issues
- Recording customer comments
= Đoạn văn không nhắc đến việc bán gói cước mới.
? What is suggested about the position? | reading.inference |
* Speaking a second language is helpful.
- It is a part-time job.
- No experience is needed.
- Employees work only in the morning.
= "Fluency in Spanish is a plus".
? By what date should applications be sent? | reading.detail |
* March 15
- March 1
- March 30
- April 15
= "by March 15".
~ representative, fluency

@f1_p7_05 p=7 d=3 t=technology u=TEST
# email | To: All Employees | From: IT Support | Date: November 3 | Subject: Password update
Dear Employees,

As part of our new security policy, all employees must change their computer passwords by Friday, November 7. —[1]— New passwords must be at least twelve characters long and include at least one number and one symbol. —[2]—

If you do not update your password by the deadline, your account will be locked, and you will need to contact IT Support to unlock it. —[3]— If you have trouble changing your password, please visit the IT help desk on the second floor. —[4]—

Thank you,
IT Support
? Why was the e-mail sent? | reading.purpose |
* To inform staff of a required change
- To announce new computers
- To report a security problem
- To introduce a new IT employee
= Yêu cầu đổi mật khẩu theo chính sách mới.
? What will happen if employees miss the deadline? | reading.detail |
* Their accounts will be locked.
- They will receive a warning letter.
- Their passwords will be reset automatically.
- They will lose their files.
= "your account will be locked".
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Staff there are available from 8 A.M. to 6 P.M." | reading.sentence_insertion | d=4
* [4]
- [1]
- [2]
- [3]
= Câu chèn nói về giờ làm của nhân viên ("Staff there") → đặt ngay sau câu nhắc "IT help desk" → [4].
~ security policy, deadline

@f1_p7_06 p=7 d=3 t=travel u=TEST
# web_page | Hotel Web page
Seaside Inn — Guest Information

Check-in: 3 P.M. | Check-out: 11 A.M.
Breakfast is served in the Ocean Room from 6:30 to 10:00 A.M. and is included in all room rates.
Free shuttle service to the airport runs every hour from 5 A.M. to 9 P.M. Please reserve a seat at the front desk at least one day in advance.
Late check-out until 1 P.M. is available for a fee of $25, depending on availability.
? What is included in the room rate? | reading.detail |
* A morning meal
- Airport parking
- Late check-out
- Dinner in the Ocean Room
= "Breakfast… is included in all room rates".
? What should guests do to use the shuttle? | reading.detail |
* Make a reservation in advance
- Pay a small fee
- Call the airport
- Wait outside the Ocean Room
= "Please reserve a seat… at least one day in advance".
? The word "runs" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* operates
- hurries
- manages
- extends
= "Free shuttle service to the airport runs every hour" → xe đưa đón chạy (hoạt động) mỗi giờ → operates.
~ shuttle, availability

@f1_p7_07 p=7 d=3 t=finance u=TEST
# letter | Letter
Dear Mr. Kowalski,

Thank you for opening a savings account with Northland Bank. Your new debit card is enclosed. For your security, the card must be activated before it can be used. You can activate it by calling 1-800-555-0177 or by logging in to our mobile app.

As a welcome gift, we will add a $50 bonus to your account once you have made at least five purchases with your new card within the first two months.

If you have any questions, please visit any Northland branch.

Sincerely,
Martina Lowe
Customer Accounts Manager
? What was sent with the letter? | reading.detail |
* A bank card
- A check
- A gift certificate
- A mobile phone
= "Your new debit card is enclosed".
? How can Mr. Kowalski activate the card? | reading.detail |
* By using an app
- By visiting a branch
- By sending an e-mail
- By returning a form
= "by calling… or by logging in to our mobile app".
? What must Mr. Kowalski do to receive a bonus? | reading.detail |
* Use his card several times
- Deposit $50 within a month
- Open a second account
- Recommend the bank to a friend
= "once you have made at least five purchases with your new card".
~ activate, enclosed

@f1_p7_08 p=7 d=4 t=manufacturing u=TEST
# article | Business News
Valley Foods to Expand Production

Valley Foods, the maker of the popular Crispy Garden line of vegetable snacks, announced on Tuesday that it will add a second production line at its plant in Fresno. —[1]— The expansion is expected to increase the company's output by forty percent.

"Demand for healthy snacks has grown much faster than we predicted," said CEO Brian Walsh. —[2]— The company currently sells its products in more than 3,000 supermarkets across the country.

Construction on the new line will begin in April and is expected to take about six months. —[3]— Valley Foods plans to hire around 120 new workers to operate the line. —[4]—
? What is the article mainly about? | reading.main_idea |
* A company's plan to increase production
- The opening of a new supermarket
- A change in company leadership
- A new type of healthy snack
= Thêm dây chuyền sản xuất để tăng sản lượng.
? According to Mr. Walsh, why is the company expanding? | reading.reason |
* Sales have grown more than expected.
- A competitor has closed.
- It wants to sell in other countries.
- Its old equipment is outdated.
= "Demand… has grown much faster than we predicted".
? When will the new production line most likely be completed? | reading.inference | d=4
* In the fall
- In the spring
- In April
- Next year
= Bắt đầu tháng 4, mất khoảng 6 tháng → khoảng tháng 10 (mùa thu).
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Hiring will begin this summer." | reading.sentence_insertion | d=4
* [4]
- [1]
- [2]
- [3]
= Câu chèn nói về tuyển dụng → đặt sau câu "plans to hire around 120 new workers" → [4].
~ output, demand

@f1_p7_09 p=7 d=4 t=retail u=TEST
# online_chat | Online chat discussion
Ana Ruiz [10:02]: Hi, I ordered a coffee table from your Web site, but I received a bookshelf instead.
Dev Patel (Homestyle Support) [10:03]: I'm very sorry about that, Ms. Ruiz. Could you give me your order number?
Ana Ruiz [10:04]: It's HS-40981.
Dev Patel (Homestyle Support) [10:06]: Thank you. I see the mistake. I've arranged for the correct table to be delivered on Thursday. Our driver will pick up the bookshelf at the same time.
Ana Ruiz [10:07]: I won't be home on Thursday until after 3.
Dev Patel (Homestyle Support) [10:08]: No problem. I've noted that delivery should be made between 3 and 7 P.M.
Ana Ruiz [10:09]: Great, thanks.
Dev Patel (Homestyle Support) [10:10]: You're welcome. I've also added a 10% discount code to your account for your next purchase.
? Why did Ms. Ruiz contact Homestyle? | reading.purpose |
* She received the wrong item.
- Her order arrived damaged.
- She wants to cancel her order.
- She was charged twice.
= Đặt bàn cà phê nhưng nhận được kệ sách.
? What will happen on Thursday? | reading.detail |
* An item will be exchanged.
- A store will open.
- A refund will be issued.
- A bookshelf will be assembled.
= Giao đúng bàn và lấy lại kệ sách cùng lúc.
? At 10:08, what does Mr. Patel mean when he writes, "No problem"? | reading.implied_meaning | d=4
* The delivery time can be adjusted.
- The order number is correct.
- The bookshelf is not damaged.
- He does not need to call a driver.
= Đáp lại việc cô không ở nhà trước 3 giờ → có thể đổi khung giờ giao.
? What does Mr. Patel offer Ms. Ruiz? | reading.offer |
* A discount on a future order
- Free assembly
- A full refund
- A gift card
= "a 10% discount code… for your next purchase".
~ arrange, discount code

@f1_p7_10 p=7 d=4 t=events u=TEST
# email | To: Ji-woo Han | From: Clara Mendes | Date: August 21 | Subject: Speaker invitation
Dear Ms. Han,

I am writing on behalf of the Coastal Small Business Association to invite you to speak at our annual conference on October 9 in Portland. Your book on starting an online business has been very popular with our members, and we believe they would greatly benefit from hearing you speak.

The talk would be forty-five minutes long, followed by a fifteen-minute question-and-answer session. We would cover your travel and hotel costs and offer a speaking fee of $1,500.

Please let me know by September 5 whether you are available.

Best regards,
Clara Mendes
Event Coordinator
? Why does Ms. Mendes write to Ms. Han? | reading.purpose |
* To ask her to give a talk
- To order copies of her book
- To invite her to join an association
- To confirm a hotel reservation
= Mời phát biểu tại hội nghị.
? What is suggested about Ms. Han? | reading.inference |
* She is an author.
- She lives in Portland.
- She owns a hotel.
- She organized last year's conference.
= "Your book on starting an online business".
? The word "cover" in paragraph 2 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* pay for
- protect
- report on
- hide
= "We would cover your travel and hotel costs" → chi trả chi phí đi lại, khách sạn → pay for.
~ on behalf of, speaking fee

// Multiple passages
@f1_p7_11 p=7 d=4 t=office u=TEST
# email | To: Facilities Team | From: Greg Holt | Date: January 14 | Subject: Meeting room equipment
Hi team,

The projector in Meeting Room C stopped working during my presentation this morning. The screen went black twice, and I had to restart it each time. Could someone take a look before Thursday? I have an important client meeting in that room at 10 A.M.

Also, the room only has six chairs. We'll need at least eight for Thursday.

Thanks,
Greg Holt
# email | To: Greg Holt | From: Linda Park, Facilities | Date: January 14 | Subject: RE: Meeting room equipment
Hi Greg,

Thanks for letting us know. Our technician checked the projector this afternoon, and it needs a replacement part, which won't arrive until next week. In the meantime, I've had a portable projector placed in the room.

As for the chairs, I'll have two more brought in from Meeting Room A on Wednesday evening.

Best,
Linda
? Why did Mr. Holt write the first e-mail? | reading.purpose |
* To report problems with a meeting room
- To book a room for a client meeting
- To request a new computer
- To complain about a presentation
= Báo máy chiếu hỏng và thiếu ghế.
? What happened during Mr. Holt's presentation? | reading.detail |
* The equipment stopped working.
- A client arrived late.
- The room was too cold.
- The lights went out.
= "The screen went black twice".
? What is indicated about the projector? | reading.detail |
* It cannot be fixed this week.
- It was replaced on Thursday.
- It was moved to Meeting Room A.
- It is brand-new.
= Cần linh kiện thay thế, tuần sau mới có.
? How many chairs will be in Meeting Room C on Thursday? | reading.cross_reference | d=5
* Eight
- Six
- Two
- Ten
= Phòng có 6 ghế + 2 ghế mang từ phòng A = 8.
? When will the chairs be moved? | reading.detail |
* On Wednesday evening
- On Thursday morning
- Next week
- This afternoon
= "on Wednesday evening".
~ portable, in the meantime

@f1_p7_12 p=7 d=4 t=travel u=TEST
# brochure | Tour brochure
Mountain Trails Adventures — Guided Hikes

Eagle Ridge (Easy) — 2 hours — $35
Pine Valley (Moderate) — 4 hours — $55, lunch included
Summit Peak (Difficult) — 7 hours — $90, lunch included
Lakeside Loop (Easy) — 3 hours — $40

All hikes depart from our office at 8 A.M. Hiking boots can be rented for $10. Groups of five or more receive a 10% discount.
# email | To: info@mountaintrails.com | From: Paul Fischer | Date: June 2 | Subject: Booking
Hello,

I'd like to book a hike for my family next Saturday. There will be four of us, including my two children, ages nine and eleven. We'd prefer something that isn't too difficult, but we would like to bring a picnic and stay out for more than two hours. We won't need lunch from you.

My son doesn't have hiking boots, so we'll need to rent a pair.

Thank you,
Paul Fischer
? What is NOT included in the brochure? | reading.not_true |
* Information about transportation
- Prices for each hike
- The departure time
- The cost of renting boots
= Tờ rơi không đề cập phương tiện đi lại.
? Which hike will Mr. Fischer most likely choose? | reading.cross_reference | d=5
* Lakeside Loop
- Eagle Ridge
- Pine Valley
- Summit Peak
= Không khó, hơn 2 giờ, không cần bữa trưa → Lakeside Loop (dễ, 3 giờ, không kèm bữa trưa).
? What is suggested about Mr. Fischer's group? | reading.cross_reference | d=4
* It will not receive a group discount.
- It includes two adults and three children.
- It has hiked with the company before.
- It will arrive after 8 A.M.
= Nhóm 4 người, giảm giá chỉ cho nhóm từ 5 người.
? What does Mr. Fischer say about his son? | reading.detail |
* He needs to rent boots.
- He is eleven years old.
- He has a food allergy.
- He has hiked Summit Peak.
= "My son doesn't have hiking boots".
? How much will Mr. Fischer pay for boot rental? | reading.cross_reference | d=4
* $10
- $20
- $40
- $5
= Thuê một đôi, giá $10.
~ moderate, rent

@f1_p7_13 p=7 d=5 t=hr u=TEST
# notice | Notice to employees
Employee Recognition Awards

Each year, Orion Logistics honors employees who have made outstanding contributions. Nominations are now open in three categories: Customer Service, Innovation, and Teamwork. Any employee may nominate a coworker by completing the form on the company intranet by November 30. Winners will be announced at the year-end dinner on December 18 and will receive a $500 bonus and an extra vacation day.
# form | Nomination Form
Nominee: Helen Cho, Warehouse Supervisor
Nominated by: Marcus Bell, Shipping Department
Category: Innovation
Date submitted: November 22

Reason: Helen designed a new labeling system for our warehouse that reduced packing errors by more than half. She also trained all twenty warehouse staff to use it in only two weeks.
# email | To: All Staff | From: Rachel Kim, HR Director | Date: December 19 | Subject: Congratulations
Dear all,

Thank you to everyone who attended last night's dinner. I'm pleased to share the names of this year's award winners again: Daniel Ortiz (Customer Service), Helen Cho (Innovation), and the Accounting Team (Teamwork).

Please join me in congratulating them!

Rachel Kim
? What is the purpose of the notice? | reading.purpose |
* To ask employees to suggest award winners
- To announce a new vacation policy
- To invite employees to a training
- To explain how bonuses are calculated
= Mở đề cử giải thưởng nhân viên.
? What is true about Mr. Bell's nomination? | reading.cross_reference | d=4
* It was submitted before the deadline.
- It was for the Teamwork category.
- It was submitted by a supervisor.
- It nominated a team.
= Nộp ngày 22/11, hạn chót 30/11.
? In the notice, the word "outstanding" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* excellent
- unpaid
- remaining
- external
= "outstanding contributions" = đóng góp xuất sắc → excellent. "unpaid", "remaining" là nghĩa khác của outstanding (khoản còn nợ).
? When were the award winners first announced? | reading.cross_reference | d=4
* On December 18
- On November 22
- On November 30
- On December 19
= Công bố tại bữa tối cuối năm 18/12; e-mail ngày 19 nói "last night's dinner".
? What will Ms. Cho most likely receive? | reading.cross_reference | d=5
* A bonus and a day off
- A promotion to manager
- A new company car
- A trip to a conference
= Cô thắng giải Innovation; người thắng nhận $500 và thêm một ngày nghỉ.
~ nomination, outstanding

@f1_p7_14 p=7 d=5 t=housing u=TEST
# advertisement | Office space for rent
Office Space for Rent — Lakeview Business Park

Suite 101: 800 sq. ft., ground floor, $1,600/month
Suite 204: 1,200 sq. ft., second floor, $2,200/month
Suite 310: 1,500 sq. ft., third floor, lake view, $3,000/month
Suite 315: 1,000 sq. ft., third floor, $1,900/month

All suites include free parking and 24-hour security. Leases are for a minimum of one year. Contact Ivan Petrov at 555-0163.
# email | To: Ivan Petrov | From: Megan Lee | Date: March 3 | Subject: Office space
Dear Mr. Petrov,

My accounting firm is growing, and we are looking for a larger office. We need at least 1,100 square feet, and our budget is no more than $2,500 per month. Because several of our older clients have difficulty with stairs, we would prefer a suite on the ground floor, but an upper floor would be acceptable if the building has an elevator.

Could I visit next week?

Megan Lee
# email | To: Megan Lee | From: Ivan Petrov | Date: March 4 | Subject: RE: Office space
Dear Ms. Lee,

Thank you for your interest. I'm afraid our only ground-floor suite is smaller than you need. However, all floors can be reached by elevator. I'd be happy to show you the suite that fits your needs on Tuesday at 10 A.M.

Ivan Petrov
? What is mentioned about all suites at Lakeview Business Park? | reading.detail |
* Parking is provided at no cost.
- They have a view of the lake.
- They can be rented by the month.
- They are on the ground floor.
= "All suites include free parking".
? Why does Ms. Lee want a new office? | reading.reason |
* Her business is expanding.
- Her current lease has ended.
- Her office is too expensive.
- She is moving to a new city.
= "My accounting firm is growing".
? Why does Ms. Lee prefer the ground floor? | reading.reason |
* Some clients find stairs difficult.
- She wants a lower rent.
- She needs to move heavy equipment.
- The upper floors are noisy.
= "several of our older clients have difficulty with stairs".
? Which suite will Mr. Petrov most likely show Ms. Lee? | reading.cross_reference | d=5
* Suite 204
- Suite 101
- Suite 310
- Suite 315
= Cần ≥1.100 sq. ft. và ≤ $2.500 → chỉ Suite 204 (1.200 sq. ft., $2.200).
? What is indicated about Suite 101? | reading.cross_reference | d=4
* It does not meet Ms. Lee's size requirement.
- It is the most expensive suite.
- It has recently been renovated.
- It is not available for one year.
= Phòng tầng trệt duy nhất (Suite 101) chỉ 800 sq. ft. < 1.100.
~ lease, suite

@f1_p7_15 p=7 d=5 t=marketing u=TEST
# article | Local business news
Greenline Cafés Launches Loyalty App

Greenline Cafés, which has fourteen locations in the region, has launched a mobile app that lets customers order ahead and collect points. Customers earn one point for every dollar spent, and 100 points can be exchanged for a free drink. During the month of May, new app users will receive 50 bonus points when they sign up.
# review | Customer review — posted May 20
I downloaded the Greenline app last week and I already love it. I ordered my morning coffee from the train and it was ready when I arrived at the Elm Street location. My only complaint is that the app doesn't let me save my favorite orders, so I have to choose everything again each time. — Tina Morales
# email | To: Tina Morales | From: Greenline Cafés | Date: May 23 | Subject: Thank you for your feedback
Dear Ms. Morales,

Thank you for your review. We're glad you're enjoying the app. You'll be happy to know that our next update, coming in June, will include a "Favorites" button. As a thank-you for your feedback, we've added 30 points to your account.

Greenline Cafés
? What is the article mainly about? | reading.main_idea |
* A new service for customers
- The opening of a new café
- A change in coffee prices
- A company's new owner
= Ứng dụng tích điểm mới.
? What is suggested about Ms. Morales? | reading.cross_reference | d=5
* She received bonus points when she signed up.
- She works at the Elm Street location.
- She has used the app for over a year.
- She prefers ordering at the counter.
= Tải app tuần trước (tháng 5) → người dùng mới trong tháng 5 nhận 50 điểm thưởng.
? What problem does Ms. Morales mention? | reading.problem |
* She cannot store her usual orders.
- Her coffee was not ready on time.
- The app is difficult to download.
- She did not receive her points.
= "the app doesn't let me save my favorite orders".
? What will happen in June? | reading.detail |
* The app will be updated.
- A new location will open.
- Points will expire.
- Prices will increase.
= "our next update, coming in June".
? How many dollars would Ms. Morales need to spend to have enough points for a free drink, not counting any bonus points? | reading.cross_reference | d=5
* $100
- $30
- $50
- $70
= 1 điểm/1 đô; 100 điểm đổi 1 đồ uống → cần tiêu $100 nếu không tính điểm thưởng.
~ loyalty, order ahead
