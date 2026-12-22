// Full test 7 — Part 7 (29 single-passage + 25 multiple-passage questions). TEST usage.
@f7_p7_01 p=7 d=2 t=transportation u=TEST
# notice | Notice
Parking Lot Repainting

The visitor parking lot will be closed on Saturday, August 9, while new lines are painted. Visitors may park on Elm Street for free that day. The lot will reopen on Sunday morning.

— Westwood Medical Center
? Why will the parking lot be closed? | reading.reason |
* Lines will be painted.
- The lot will be expanded.
- A special event will be held.
- The surface will be repaired.
= Sơn lại vạch.
? Where can visitors park on August 9? | reading.detail |
* On Elm Street
- In the staff lot
- In a garage
- At a nearby mall
= Đỗ miễn phí trên phố Elm.

@f7_p7_02 p=7 d=3 t=office u=TEST
# text_message | Text message chain
Ben Tracy [3:20 P.M.]: Hi Ana, the client from Hanson Foods just arrived early for the 4 o'clock meeting.
Ana Reyes [3:21 P.M.]: Oh! I'm still at the bank. I'll be back in 15 minutes.
Ben Tracy [3:22 P.M.]: No worries. I'll offer him some coffee and show him the new product samples.
Ana Reyes [3:23 P.M.]: Perfect, thanks.
? Why does Mr. Tracy contact Ms. Reyes? | reading.purpose | word_repeat
* A guest came before the scheduled time.
- A 4 o'clock meeting was moved.
- He needs money from the bank.
- Some product samples have not arrived.
= Khách đến sớm cho cuộc họp 4 giờ.
? At 3:22 P.M., what does Mr. Tracy mean when he writes, "No worries"? | reading.implied_meaning | implied_meaning | r=1
* He can take care of the client until Ms. Reyes returns.
- He will reschedule the meeting.
- The client is not in a hurry.
- He has already finished the meeting.
= Ms. Reyes báo còn 15 phút nữa mới về → ông trấn an và sẽ tiếp khách (mời cà phê, cho xem mẫu sản phẩm).

@f7_p7_03 p=7 d=2 t=retail u=TEST
# advertisement | Advertisement
Main Street Books — Used Book Sale!
Saturday and Sunday, 9 A.M.–5 P.M.
All used books: $2 each or 3 for $5
Proceeds go to the Main Street Literacy Program.
Donations of gently used books are welcome all week.
? What is the purpose of the advertisement? | reading.purpose |
* To announce a book sale
- To introduce a new bookstore
- To recruit volunteers
- To promote a reading class
= Bán sách cũ.
? What will happen to the money raised? | reading.detail |
* It will support a reading program.
- It will be used to buy new books.
- It will be given to authors.
- It will pay for store repairs.
= Ủng hộ chương trình xóa mù chữ.

@f7_p7_04 p=7 d=3 t=hr u=TEST
# email | To: Megan Ross | From: Tom Fielding | Date: June 4 | Subject: Welcome
Dear Megan,

Welcome to Fielding & Co.! We're delighted that you're joining our design team on Monday, June 9. Please arrive at 9 A.M. and ask for me at the reception desk.

On your first day, you'll meet the team, set up your computer, and attend a short safety briefing. Lunch will be provided.

Please bring a photo ID and your bank details so we can complete your payroll information.

Best regards,
Tom Fielding
Design Director
? Why was the e-mail sent? | reading.purpose |
* To welcome a new employee
- To schedule an interview
- To announce a promotion
- To request design work
= Chào mừng nhân viên mới.
? What will Ms. Ross do on her first day? | reading.detail |
* Attend a safety briefing
- Meet a client
- Give a presentation
- Travel to another office
= Buổi phổ biến an toàn.
? What is Ms. Ross asked to bring? | reading.request |
* Identification
- A laptop
- Her lunch
- Design samples
= Giấy tờ có ảnh.

@f7_p7_05 p=7 d=4 t=events u=TEST
# form | Registration Form
Hillside Marathon — Registration
Name: Carla Diaz
Race: Half Marathon (21 km)
T-shirt size: Medium
Emergency contact: Luis Diaz, 555-0181
Registration fee: $45 (includes T-shirt and finisher's medal)
Early registration discount (before May 1): −$10
Amount paid: $35
? Which race will Ms. Diaz run? | reading.detail | word_repeat
* A 21-kilometer race
- The full marathon
- A 10-kilometer race
- A 45-kilometer race
= Half Marathon (21 km). D lặp số 45 (phí).
? What is NOT included in the registration fee? | reading.detail | not_mentioned
* A meal
- A T-shirt
- A medal
- Race entry
= "includes T-shirt and finisher's medal".
? What can be inferred about Ms. Diaz? | reading.inference | inference
* She signed up before May.
- She will run with Luis Diaz.
- She paid the full registration fee.
- She ordered a large T-shirt.
= Được giảm $10 cho đăng ký trước 1/5.

@f7_p7_06 p=7 d=3 t=finance u=TEST
# article | Business Brief
Local Bank Launches Mobile Service

Pinewood Savings Bank announced on Tuesday that customers can now deposit checks using their smartphones. Customers simply take a photo of the front and back of a check through the bank's app.

"This will save our customers a trip to the branch," said bank president Helen Moore. The service is free, and deposits made before 6 P.M. will be available the next business day.
? What is the article mainly about? | reading.main_idea |
* A new banking service
- A new bank branch
- A change in bank fees
- A new bank president
= Gửi séc qua điện thoại.
? According to Ms. Moore, what is an advantage of the service? | reading.detail |
* Customers will not need to visit a branch.
- Customers will earn more interest.
- Customers can borrow money faster.
- Customers can pay bills abroad.
= Tiết kiệm chuyến đi tới chi nhánh.
? What is stated about the service? | reading.detail |
* It has no fee.
- It is available only on weekends.
- It requires a new account.
- It works only for large checks.
= Miễn phí.

@f7_p7_07 p=7 d=3 t=travel u=TEST
# review | Hotel Review
Parkside Hotel ★★★★☆
Reviewed by Marcus Hill

I stayed at the Parkside Hotel for a conference. — [1] — The location is excellent — it's right across from the convention center. — [2] — My room was spacious and quiet, and the bed was very comfortable. — [3] — The only downside was the Wi-Fi, which was slow in the evenings. — [4] — The staff were helpful and even printed my presentation slides for free.
? Why did Mr. Hill stay at the hotel? | reading.reason |
* To attend a conference
- To go on vacation
- To visit family
- To interview for a job
= Dự hội nghị.
? What does Mr. Hill say about his room? | reading.detail |
* It was large.
- It was noisy.
- It had a view of the park.
- It was too small.
= "spacious".
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "I had to go down to the lobby to send some large files." | reading.sentence_insertion | sentence_insert | r=1
* [4]
- [1]
- [2]
- [3]
= Phải xuống sảnh để gửi tệp vì Wi-Fi chậm → đặt ngay sau "The only downside was the Wi-Fi, which was slow in the evenings" ([4]).

@f7_p7_08 p=7 d=5 t=manufacturing u=TEST
# article | Industry News
Carver Plastics Goes Green

Carver Plastics, a manufacturer of food containers, announced yesterday that it will switch to using 100 percent recycled plastic by the end of next year. — [1] —

The company has invested $5 million in new equipment that can clean and process used plastic. — [2] — According to CEO Lisa Carver, the change will reduce the company's carbon emissions by nearly 30 percent.

Several large supermarket chains have already expressed interest in the new products. — [3] — Carver Plastics also plans to open a recycling collection center in town next spring. — [4] —
? What is the article mainly about? | reading.main_idea | word_repeat
* A manufacturer's plan to use reused materials
- A supermarket's new recycling program
- A company's change of chief executive
- The opening of a new plastics factory
= Chuyển sang 100% nhựa tái chế.
? According to Ms. Carver, what will be a result of the change? | reading.detail |
* Lower emissions
- Higher prices
- More jobs
- Faster production
= Giảm khí thải gần 30%.
? What is indicated about supermarket chains? | reading.inference | word_repeat
* Some may become customers.
- They will open collection centers.
- They have invested $5 million.
- They will stop selling plastic containers.
= "expressed interest in the new products". B, C lặp chi tiết của Carver Plastics.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Residents will be able to drop off plastic bottles and containers there." | reading.sentence_insertion | sentence_insert
* [4]
- [1]
- [2]
- [3]
= "there" chỉ "recycling collection center" ngay trước [4].

@f7_p7_09 p=7 d=4 t=office u=TEST
# email | To: All Employees | From: Diane Ward | Date: March 3 | Subject: New coffee machines
Dear all,

I'm happy to announce that new coffee machines will be installed in all kitchens next Monday. The machines can make espresso, cappuccino, and hot chocolate.

Unlike our old machines, the new ones require a staff ID card. Each employee will receive five free drinks per week. Additional drinks will cost 50 cents each and will be deducted from your monthly pay.

Please note that the kitchens will be closed on Monday morning from 8 to 10 A.M. during installation.

Diane Ward
Office Services
? What is the purpose of the e-mail? | reading.purpose |
* To announce new equipment
- To introduce a new café
- To explain a salary change
- To request kitchen volunteers
= Máy pha cà phê mới.
? What is needed to use the new machines? | reading.detail |
* An ID card
- Coins
- A smartphone app
- A password
= Thẻ nhân viên.
? How will employees pay for extra drinks? | reading.detail |
* Through their salary
- With cash
- By credit card
- At the front desk
= Trừ vào lương tháng.
? The word "note" in paragraph 3 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* be aware
- write down
- sign
- mention
= "Please note that the kitchens will be closed" → xin lưu ý (biết rằng) → be aware.

@f7_p7_10 p=7 d=4 t=retail u=TEST
# text_message | Online chat discussion
Kim Nguyen [11:00 A.M.]: The customer who ordered the custom sofa just called. She wants to change the fabric color.
Joe Martin [11:02 A.M.]: Has production started?
Kim Nguyen [11:03 A.M.]: Not yet. It's scheduled for tomorrow.
Joe Martin [11:04 A.M.]: Then it's no problem. Just update the order form.
Rosa Lima [11:06 A.M.]: The new color might cost more, though. Let me check the price list.
Rosa Lima [11:09 A.M.]: Yes, it's $50 extra.
Kim Nguyen [11:10 A.M.]: I'll let her know.
? What does the customer want to do? | reading.request |
* Change a fabric
- Cancel an order
- Get a refund
- Pick up a sofa early
= Đổi màu vải.
? At 11:04 A.M., what does Mr. Martin mean when he writes, "Then it's no problem"? | reading.implied_meaning |
* The change can still be made.
- The customer will not be charged.
- The sofa is ready.
- The order is canceled.
= Chưa sản xuất nên đổi được.
? What will Ms. Nguyen most likely do next? | reading.next_action |
* Tell the customer about an extra cost
- Start production
- Order new fabric
- Call a supplier
= Báo khách phụ phí $50.

// Multiple passages
@f7_p7_11 p=7 d=4 t=events u=TEST
# notice | Class Schedule
Lakeside Community Center — Fall Classes
Photography for Beginners — Tuesdays, 7–9 P.M. — $120
Spanish Conversation — Wednesdays, 6–7:30 P.M. — $90
Pottery — Saturdays, 10 A.M.–12 P.M. — $150 (materials included)
All classes run for eight weeks, beginning September 9.
Lakeside residents receive a 20% discount.
# email | To: Lakeside Community Center | From: Oliver Grant | Date: August 28 | Subject: Registration
Hello,

I'd like to sign up for the pottery class. I recently moved to Lakeside, so I believe I qualify for the resident discount. What do I need to show to prove my address?

Also, do I need to bring anything to the first class?

Oliver Grant
? In the notice, the word "run" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* last
- race
- manage
- operate
= "All classes run for eight weeks" → các lớp kéo dài tám tuần → last.
? On what day will Mr. Grant attend class? | reading.cross_reference |
* Saturday
- Tuesday
- Wednesday
- Sunday
= Lớp gốm vào thứ Bảy.
? How much will Mr. Grant most likely pay? | reading.cross_reference |
* $120
- $150
- $90
- $96
= 150 × 0.8 = 120.
? What does Mr. Grant ask about? | reading.request |
* Proof of residence
- Parking
- Class size
- Payment methods
= Cần giấy tờ chứng minh địa chỉ.
? What is suggested about Mr. Grant's question about supplies? | reading.cross_reference |
* The class already includes materials.
- He must buy his own clay.
- Supplies are sold separately.
- The class requires a camera.
= Lớp gốm đã bao gồm vật liệu.

@f7_p7_12 p=7 d=5 t=office u=TEST
# notice | Office Notice
Printer Use Policy — Effective October 1
• Color printing must be approved by a department manager.
• Black-and-white printing: no limit.
• Please print double-sided whenever possible.
• Large print jobs (over 100 pages) should be sent to the copy center on the ground floor.
Questions? Contact IT at extension 300.
# email | To: IT Support | From: Grace Lin | Date: October 6 | Subject: Printing question
Hi,

I need to print 150 copies of a two-page color brochure for a client meeting on Thursday. My manager, Paul Evans, has already approved it. Should I send the job to the printer on my floor?

Thanks,
Grace Lin
? What is the purpose of the notice? | reading.purpose |
* To explain new rules for office printing
- To announce the opening of a copy center
- To introduce a new IT employee
- To request that staff stop printing in color
= Quy định dùng máy in từ 1/10. D sai: in màu vẫn được nếu có duyệt.
? What has Ms. Lin already done? | reading.cross_reference | cross_reference
* Met one requirement of the policy
- Sent her job to the copy center
- Printed a sample brochure
- Called IT at extension 300
= Quản lý đã duyệt in màu.
? Where should Ms. Lin's print job most likely be sent? | reading.cross_reference | cross_reference
* To the ground floor
- To the printer on her floor
- To the IT department
- To the client's office
= 150 bản × 2 trang = 300 trang > 100 → trung tâm sao chụp tầng trệt.
? What is suggested about Mr. Evans? | reading.inference | inference
* He manages a department.
- He works in IT.
- He is the client.
- He operates the copy center.
= Chỉ quản lý phòng mới được duyệt in màu.
? What is true about Ms. Lin's request? | reading.cross_reference | word_repeat
* It was made after the policy took effect.
- It was made before October 1.
- It is for a meeting on October 6.
- It is for black-and-white copies.
= Gửi 6/10, sau ngày áp dụng 1/10. C lặp "October 6" (ngày gửi e-mail).

@f7_p7_13 p=7 d=5 t=travel u=TEST
# advertisement | Advertisement
Alpine Adventures — Winter Ski Packages
Weekend Package (2 nights): $350 per person
Week Package (6 nights): $900 per person
All packages include lodging, breakfast, and lift tickets.
Ski equipment rental: $30 per day
Book by November 30 and receive a free ski lesson!
# email | To: bookings@alpineadventures.com | From: Laura Kent | Date: November 20 | Subject: Booking
Hello,

I'd like to book the week package for two people from January 5. My husband has his own skis, but I will need to rent equipment for the whole stay.

Also, are pets allowed? We may bring our small dog.

Laura Kent
# email | To: Laura Kent | From: Alpine Adventures | Date: November 21 | Subject: RE: Booking
Dear Ms. Kent,

Thank you for your booking. We have reserved a cabin for you from January 5 to 11. Unfortunately, pets are not allowed in our lodging. However, there is a pet hotel in the village, about five minutes away.

Alpine Adventures
? What is included in all packages? | reading.detail |
* Breakfast
- Dinner
- Equipment rental
- Airport transportation
= Bữa sáng, chỗ ở, vé cáp treo.
? How much will Ms. Kent pay for her equipment rental? | reading.cross_reference |
* $180
- $30
- $360
- $210
= 6 ngày × $30.
? What will Ms. Kent most likely receive? | reading.cross_reference |
* A free lesson
- A room upgrade
- A free dinner
- A discount on equipment
= Đặt trước 30/11.
? What is the problem with Ms. Kent's request? | reading.problem |
* Animals are not permitted.
- The dates are unavailable.
- The cabin is too small.
- The package price has changed.
= Không cho thú cưng.
? What does Alpine Adventures suggest? | reading.suggestion |
* A nearby pet hotel
- A different cabin
- A later date
- A shorter stay
= Khách sạn thú cưng gần đó.

@f7_p7_14 p=7 d=5 t=hr u=TEST
# notice | Job Posting
Harbor City Museum — Weekend Tour Guide
Responsibilities: leading group tours, answering visitors' questions, and assisting with special events.
Requirements: strong public speaking skills; interest in history. A second language is preferred.
Schedule: Saturdays and Sundays, 10 A.M.–4 P.M.
Apply by e-mail to jobs@harborcitymuseum.org by February 28.
# email | To: jobs@harborcitymuseum.org | From: Chen Wei | Date: February 20 | Subject: Weekend Tour Guide
Dear Hiring Manager,

I am applying for the weekend tour guide position. I am a history teacher at Harbor City High School, and I often lead student trips to museums. I speak English and Mandarin fluently.

I am available every weekend. My résumé is attached.

Chen Wei
# email | To: Chen Wei | From: Harbor City Museum | Date: February 25 | Subject: Interview
Dear Mr. Chen,

Thank you for your application. We would like to invite you to an interview on March 4 at 3 P.M. As part of the interview, you will give a five-minute tour of our Ancient Ships gallery. Please prepare in advance.

Harbor City Museum
? What is one responsibility of the job? | reading.detail |
* Helping with special events
- Repairing exhibits
- Selling tickets
- Teaching classes
= Hỗ trợ sự kiện đặc biệt.
? What qualification does Mr. Chen have that is preferred? | reading.cross_reference |
* He speaks a second language.
- He has worked at a museum.
- He has a history degree.
- He lives near the museum.
= Biết tiếng Quan Thoại.
? What is Mr. Chen's current job? | reading.detail |
* Teacher
- Tour guide
- Museum curator
- Translator
= Giáo viên lịch sử.
? In the first e-mail, the word "lead" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* guide
- win
- control
- begin
= "I often lead student trips to museums" → dẫn học sinh đi tham quan → guide.
? Why is Mr. Chen likely a good fit for the schedule? | reading.cross_reference |
* He is free on weekends.
- He works only mornings.
- He lives in the museum.
- He can work weekdays.
= Rảnh mọi cuối tuần, công việc là thứ Bảy, Chủ nhật.

@f7_p7_15 p=7 d=5 t=marketing u=TEST
# email | To: Design Team | From: Anna Price | Date: May 5 | Subject: Trade show booth
Hi team,

We have a booth at the Home Expo from June 20 to 22. We need a large banner, 200 product brochures, and 500 business cards. Please get quotes from a few printers. The total budget is $800, and everything must be delivered by June 15.

Anna
# form | Printing Quotes
Printer — Banner — Brochures (200) — Business cards (500) — Delivery
FastPrint — $250 — $300 — $150 — 5 days
PrintPro — $300 — $350 — $200 — 3 days
EcoPrint — $200 — $250 — $100 — 20 days
QuickCopy — $280 — $320 — $180 — 7 days
# email | To: Anna Price | From: Ben Hall | Date: May 28 | Subject: RE: Trade show booth
Hi Anna,

I've ordered everything from the printer with the lowest total cost that can deliver on time. I placed the order today, so we should have everything well before the deadline.

Ben
? What event is Ms. Price preparing for? | reading.purpose |
* A trade show
- A product launch party
- A client dinner
- A training workshop
= Home Expo.
? Which printer is over budget? | reading.cross_reference |
* PrintPro
- FastPrint
- EcoPrint
- QuickCopy
= 300 + 350 + 200 = 850 > 800.
? Why did Mr. Hall not choose EcoPrint? | reading.cross_reference |
* It could not deliver in time.
- It was too expensive.
- It did not print banners.
- It had poor reviews.
= Đặt 28/5 + 20 ngày = 17/6 > 15/6.
? Which printer did Mr. Hall most likely choose? | reading.cross_reference |
* FastPrint
- PrintPro
- EcoPrint
- QuickCopy
= FastPrint $700 < QuickCopy $780.
? What will be the total printing cost? | reading.cross_reference |
* $700
- $550
- $780
- $850
= 250 + 300 + 150.
