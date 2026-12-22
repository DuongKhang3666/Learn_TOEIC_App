// Full test 4 — Part 7 (29 single-passage + 25 multiple-passage questions). TEST usage.
@f4_p7_01 p=7 d=2 t=dining u=TEST
# notice | Notice
Café Bellini — Holiday Hours

Please note that Café Bellini will be closed on Thursday, November 27. On Friday, November 28, we will open at 10 A.M. instead of 7 A.M. Regular hours resume on Saturday. We wish all our customers a happy holiday!
? What is the purpose of the notice? | reading.purpose |
* To announce a change in opening hours
- To advertise a holiday menu
- To introduce a new café
- To hire seasonal staff
= Thay đổi giờ mở cửa dịp lễ.
? When will the café open late? | reading.detail |
* On Friday
- On Thursday
- On Saturday
- On Sunday
= Thứ Sáu mở lúc 10 giờ.

@f4_p7_02 p=7 d=3 t=office u=TEST
# text_message | Text message chain
Leah Grant [11:02 A.M.]: Hi Victor, are you still at the supply store?
Victor Hale [11:03 A.M.]: Yes, just paying now.
Leah Grant [11:04 A.M.]: Could you also pick up two boxes of blue pens? We're almost out.
Victor Hale [11:05 A.M.]: Sure thing. Anything else?
Leah Grant [11:06 A.M.]: That's it, thanks!
? What is suggested about Mr. Hale? | reading.inference | inference
* He has not left the store yet.
- He forgot to buy pens.
- He works at the supply store.
- He is waiting at a bank.
= "just paying now" → vẫn ở cửa hàng.
? At 11:05 A.M., what does Mr. Hale mean when he writes, "Sure thing"? | reading.implied_meaning | implied_meaning
* He agrees to an additional purchase.
- He is certain that the office has enough pens.
- He has already paid for the pens.
- He knows that blue pens are on sale.
= Đồng ý mua thêm hai hộp bút xanh.

@f4_p7_03 p=7 d=2 t=events u=TEST
# advertisement | Advertisement
Lakeside Summer Concerts

Enjoy free outdoor concerts every Sunday evening in July at Lakeside Park. Music starts at 6 P.M. Bring a blanket or a chair. Food trucks will be on site. In case of rain, concerts will move to the Lakeside Community Center.
? What is suggested about the concerts? | reading.inference |
* They do not require tickets.
- They take place indoors.
- They are held every evening.
- They include a dinner.
= "free outdoor concerts".
? What will happen if it rains? | reading.detail |
* The concerts will be moved.
- The concerts will be canceled.
- The concerts will start later.
- Tickets will be refunded.
= Chuyển vào trung tâm cộng đồng.

@f4_p7_04 p=7 d=3 t=finance u=TEST
# email | To: Kevin Marsh | From: Silverline Bank | Date: February 12 | Subject: Account notice
Dear Mr. Marsh,

We noticed that your checking account balance has been below the minimum of $500 for two consecutive months. As a result, a monthly service fee of $8 will be charged starting March 1.

To avoid this fee, simply keep at least $500 in your account or set up a direct deposit of your salary.

If you have questions, please visit any of our branches or call us at 555-0122.

Silverline Bank
? Why was the e-mail sent? | reading.purpose |
* To warn about a fee
- To offer a loan
- To confirm a deposit
- To announce a new branch
= Cảnh báo phí dịch vụ.
? What is stated about Mr. Marsh's account? | reading.detail |
* Its balance has been low.
- It has been closed.
- It was opened recently.
- It has a high interest rate.
= Dưới mức tối thiểu hai tháng.
? The word "keep" in paragraph 2 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* maintain
- delay
- protect
- hide
= "simply keep at least $500 in your account" → duy trì số dư tối thiểu → maintain.

@f4_p7_05 p=7 d=4 t=hr u=TEST
# notice | Job Posting
Part-Time Delivery Driver — Fresh Basket Market
Hours: Weekends, 8 A.M. to 4 P.M.
Requirements: valid driver's license, clean driving record, ability to lift up to 20 kilograms.
We offer competitive pay and a 15% employee discount on all groceries.
Apply in person at our customer service desk or online at freshbasket.com/jobs.
? What is indicated about the position? | reading.inference | word_repeat
* It does not involve weekday work.
- It is located at a customer service desk.
- It is a full-time position.
- It offers free groceries.
= Chỉ cuối tuần. B lặp "customer service desk" (nơi nộp đơn); D: chỉ giảm 15%.
? What is a requirement for the job? | reading.detail |
* Physical strength to handle loads
- Previous work at a market
- A personal delivery van
- Experience as a cashier
= Nâng được tới 20 kg.
? How can people apply for the position? | reading.detail | not_mentioned
* By visiting the store or a Web site
- By sending an e-mail to the manager
- By calling the store
- By mailing a résumé
= "in person ... or online".

@f4_p7_06 p=7 d=3 t=travel u=TEST
# email | To: Jessica Lowe | From: Mountain View Lodge | Date: May 2 | Subject: Reservation confirmation
Dear Ms. Lowe,

Thank you for booking with Mountain View Lodge. This e-mail confirms your reservation for a cabin from June 14 to June 17 for two adults.

Check-in begins at 3 P.M., and check-out is at 11 A.M. Please note that our restaurant will be closed for renovation during your stay; however, each cabin has a fully equipped kitchen.

We look forward to welcoming you.

Mountain View Lodge
? What is the purpose of the e-mail? | reading.purpose |
* To confirm a booking
- To cancel a reservation
- To advertise a restaurant
- To request a payment
= Xác nhận đặt phòng.
? How many nights will Ms. Lowe stay? | reading.detail |
* Three
- Two
- Four
- Five
= 14–17 tháng 6 → ba đêm.
? What is indicated about the lodge? | reading.inference |
* Its restaurant will be unavailable.
- Its cabins have no kitchens.
- It is fully booked in June.
- It offers free breakfast.
= Nhà hàng đóng cửa sửa chữa.

@f4_p7_07 p=7 d=3 t=technology u=TEST
# article | Local Business
Startup Brings Robots to Restaurants

KitchenBot, a startup based in Harrisville, has begun testing robots that can prepare salads in restaurant kitchens. The robots can make a salad in under one minute and are designed to reduce waiting times during busy lunch hours.

Three local restaurants are taking part in the trial, which will run until December. "Our staff can now spend more time with customers," said Ana Ruiz, owner of Green Plate Café, one of the participants. KitchenBot plans to sell the robots nationwide next year.
? What is the article mainly about? | reading.main_idea |
* A trial of a new technology
- The opening of a restaurant
- A shortage of kitchen workers
- A cooking competition
= Thử nghiệm robot làm salad.
? What is the purpose of the robots? | reading.detail |
* To serve customers faster
- To clean kitchens
- To deliver food
- To take orders
= Giảm thời gian chờ.
? The word "run" in paragraph 2 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* continue
- hurry
- direct
- cost
= "the trial, which will run until December" → chương trình thử nghiệm kéo dài đến tháng 12 → continue.

@f4_p7_08 p=7 d=5 t=office u=TEST
# email | To: All Employees | From: Brian Cole | Date: June 3 | Subject: Parking garage
Dear colleagues,

As many of you know, the parking garage beneath our building will be repaired beginning June 16. — [1] — The work is expected to take about six weeks.

During this period, the company has arranged for employees to park at the Lincoln Street lot, about a ten-minute walk from our office. — [2] — A free shuttle bus will run between the lot and our main entrance every fifteen minutes from 7 A.M. to 7 P.M.

Employees who usually bike to work may continue using the bicycle racks near the side entrance. — [3] —

Thank you for your understanding. — [4] —

Brian Cole
Facilities Manager
? Why was the e-mail sent? | reading.purpose | word_repeat
* To describe changes during a construction project
- To encourage employees to bike to work
- To announce the opening of a new parking garage
- To introduce a shuttle service to a train station
= Gara sửa chữa, sắp xếp đỗ xe tạm. B lặp "bike"; C sai: gara được sửa, không phải mới.
? What is indicated about the Lincoln Street lot? | reading.detail |
* Employees can reach the office from it on foot.
- It will be repaired after June 16.
- It is beneath the office building.
- It charges employees a small fee.
= "about a ten-minute walk from our office".
? What is NOT mentioned about the shuttle bus? | reading.not_true | not_mentioned
* Who will drive it
- How often it runs
- What it costs
- Where it stops
= Có nêu: miễn phí, 15 phút/chuyến, bãi xe ↔ cửa chính. Không nói tài xế.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Those racks will not be affected by the repairs." | reading.sentence_insertion | sentence_insert
* [3]
- [1]
- [2]
- [4]
= "Those racks" chỉ "bicycle racks" ngay trước [3].

@f4_p7_09 p=7 d=4 t=marketing u=TEST
# review | Product Review
SoundWave Mini Speaker ★★★★☆
Reviewed by Priya Shah

I bought the SoundWave Mini for outdoor parties, and I've been very pleased. — [1] — The sound is clear and surprisingly loud for such a small speaker. It is also waterproof, so I don't worry about using it by the pool. — [2] —

My only complaint is the battery life. The box says twelve hours, but mine lasts about eight. — [3] — Still, it charges quickly. At $59, it's a great value, and I've already recommended it to friends. — [4] —
? Why did Ms. Shah buy the speaker? | reading.reason |
* To use at outdoor events
- To use in her car
- To give as a gift
- To use in her office
= Dùng cho tiệc ngoài trời.
? What does Ms. Shah say about the speaker? | reading.detail |
* It can get wet.
- It is heavy.
- It is expensive.
- It is hard to use.
= Chống nước.
? What problem does Ms. Shah mention? | reading.problem |
* The battery does not last as long as stated.
- The sound is unclear.
- It takes long to charge.
- It broke after a week.
= Pin chỉ khoảng 8 tiếng.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "That is still enough for most parties, though." | reading.sentence_insertion | sentence_insert | r=1
* [3]
- [1]
- [2]
- [4]
= Câu này nói về thời lượng pin → đặt ngay sau "mine lasts about eight" ([3]); "though" thể hiện ý nhượng bộ trước lời phàn nàn.

@f4_p7_10 p=7 d=4 t=manufacturing u=TEST
# text_message | Online chat discussion
Gary Novak [8:15 A.M.]: The shipment of steel parts from Delmar Supply hasn't arrived. It was due yesterday.
Sandra Liu [8:17 A.M.]: I just called them. Their truck broke down on the highway.
Gary Novak [8:18 A.M.]: We need those parts to start assembly on line two today.
Peter Yoon [8:20 A.M.]: We have enough in storage for the morning shift.
Sandra Liu [8:21 A.M.]: Delmar says the parts will be here by 1 P.M.
Gary Novak [8:22 A.M.]: Okay, that should work. Peter, please move the stored parts to line two.
? What problem is being discussed? | reading.problem |
* A delivery is late.
- A machine is broken.
- A worker is absent.
- An order was canceled.
= Lô hàng thép chưa đến.
? Why did the shipment not arrive? | reading.reason |
* A vehicle had mechanical trouble.
- The parts were out of stock.
- The address was wrong.
- The weather was bad.
= Xe tải hỏng trên đường cao tốc.
? At 8:22 A.M., what does Mr. Novak mean when he writes, "that should work"? | reading.implied_meaning |
* Production can continue as planned.
- A machine has been repaired.
- The order should be canceled.
- A new supplier is needed.
= Đủ hàng tồn buổi sáng, phụ tùng đến lúc 1 giờ.

// Multiple passages
@f4_p7_11 p=7 d=4 t=events u=TEST
# notice | Workshop Announcement
Hartford Public Library — Free Computer Workshops
Tuesday, Oct. 7: Introduction to E-mail (10 A.M.)
Thursday, Oct. 9: Creating Spreadsheets (2 P.M.)
Tuesday, Oct. 14: Online Safety (10 A.M.)
Thursday, Oct. 16: Video Calls for Beginners (2 P.M.)
Each workshop lasts 90 minutes. Space is limited to 12 people. Register at the front desk or call 555-0160.
# email | To: Hartford Public Library | From: Doris Kent | Date: October 3 | Subject: Workshop registration
Hello,

I would like to register for the workshop on video calls. My grandchildren live overseas, and I want to see them more often. Unfortunately, I have a doctor's appointment that afternoon until 2:30. Would I still be able to join if I arrive late?

Thank you,
Doris Kent
? What is indicated about the workshops? | reading.inference |
* They are free of charge.
- They last two hours.
- They are held online.
- They are for children.
= "Free Computer Workshops".
? How can people register? | reading.detail |
* By phone
- By e-mail only
- Through a website
- By mail
= Đăng ký tại quầy hoặc gọi điện.
? Why does Ms. Kent want to attend? | reading.reason |
* To communicate with her family
- To find a job
- To start a business
- To help her friends
= Muốn gặp cháu ở nước ngoài.
? On what day does Ms. Kent have a medical appointment? | reading.cross_reference |
* October 16
- October 7
- October 9
- October 14
= Hội thảo gọi video vào 16/10.
? What does Ms. Kent ask about? | reading.request |
* Arriving after the start time
- Bringing a guest
- Getting a refund
- Borrowing a laptop
= Hỏi có được đến muộn không.

@f4_p7_12 p=7 d=5 t=retail u=TEST
# form | Order Confirmation
Homestyle Online — Order #55821
Customer: Ryan Patel
Items:
1 × Desk lamp (black) — $34
2 × Throw pillows (gray) — $18 each
1 × Wall clock — $27
Shipping: Standard (5–7 business days) — Free on orders over $75
Order date: March 2
# email | To: support@homestyle.com | From: Ryan Patel | Date: March 9 | Subject: Order #55821
Hello,

My order arrived today, but one of the items is not what I ordered. Instead of a black desk lamp, I received a white one. Everything else was correct.

I would like to exchange the lamp for the correct color. Could you send me a return label?

Thanks,
Ryan Patel
? What is indicated about Mr. Patel's order? | reading.cross_reference | cross_reference
* It qualified for free shipping.
- It included three throw pillows.
- It was sent by express delivery.
- It contained a white lamp.
= Tổng $97 > $75 → miễn phí. D: lamp đặt là màu đen.
? What was the total cost of the pillows? | reading.detail | word_repeat
* $36
- $18
- $34
- $75
= 2 × $18. B là giá một cái, D là mức miễn phí vận chuyển.
? What problem does Mr. Patel report? | reading.problem |
* He received an item in a different color.
- One of his items was missing.
- His wall clock was damaged.
- He was charged for shipping.
= Nhận đèn trắng thay vì đen.
? What is suggested about the delivery? | reading.cross_reference | cross_reference
* It arrived within the expected time.
- It arrived earlier than expected.
- It was later than promised.
- It took two business days.
= Đặt 2/3, nhận 9/3 ≈ 5 ngày làm việc, trong khoảng 5–7.
? What does Mr. Patel want? | reading.request | word_repeat
* To replace an item
- To get his money back
- To change his shipping method
- To order a second lamp
= "exchange the lamp for the correct color".

@f4_p7_13 p=7 d=5 t=hr u=TEST
# notice | Training Schedule
Orion Tech — New Employee Orientation (Week of April 7)
Monday: Company overview and building tour — Room A
Tuesday: IT systems and security — Computer Lab
Wednesday: Health and safety — Room B
Thursday: Department meetings — individual departments
Friday: Lunch with senior management — Cafeteria
All sessions begin at 9:00 A.M.
# email | To: Michelle Tran | From: Oscar Bell | Date: April 4 | Subject: Orientation
Hi Michelle,

Welcome to Orion Tech! I'm your supervisor in the marketing department. I've just learned that our department will be at a client's office all day on Thursday. Instead, I'd like you to join us there. We'll leave from the main lobby at 8:30 A.M.

See you next week,
Oscar
# email | To: Oscar Bell | From: Michelle Tran | Date: April 4 | Subject: RE: Orientation
Hi Oscar,

Thank you for the warm welcome. I'll be in the lobby at 8:30 on Thursday. Should I bring anything with me?

Best,
Michelle
? What will new employees do on Monday? | reading.detail |
* Tour the building
- Meet senior managers
- Learn about IT security
- Attend department meetings
= Tổng quan công ty và tham quan.
? Who is Mr. Bell? | reading.detail |
* A marketing supervisor
- A new employee
- A client
- An IT manager
= Giám sát phòng marketing.
? What session will Ms. Tran miss? | reading.cross_reference |
* Department meetings
- Health and safety
- Lunch with senior management
- IT systems and security
= Thứ Năm là họp phòng ban.
? In the second e-mail, the word "warm" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* friendly
- hot
- heated
- early
= "Thank you for the warm welcome" → sự chào đón nồng hậu → friendly.
? What does Ms. Tran ask about? | reading.request |
* What she should bring
- Where the client's office is
- When the session ends
- Who else will attend
= "Should I bring anything with me?"

@f4_p7_14 p=7 d=5 t=travel u=TEST
# advertisement | Advertisement
Blue Coast Tours — Island Hopping Day Trips
Visit three beautiful islands in one day!
Departures: daily at 8 A.M. from Pier 4
Adults: $95 | Children (under 12): $50
Price includes lunch, snorkeling equipment, and a professional guide.
Book online and save 10%!
# email | To: info@bluecoasttours.com | From: Hannah Ford | Date: July 10 | Subject: Booking question
Hello,

I'd like to book your island tour for my family on July 18: two adults and two children, ages 8 and 14. Could you tell me the total price if I book through your website?

Also, my younger child cannot swim well. Are life jackets provided?

Hannah Ford
# email | To: Hannah Ford | From: Blue Coast Tours | Date: July 11 | Subject: RE: Booking question
Dear Ms. Ford,

Thank you for your interest. Life jackets in all sizes are provided at no extra cost, and our guides stay close to children at all times.

Please note that on July 18 the tour will depart at 9 A.M. instead of 8 A.M. due to scheduled maintenance at the pier.

Blue Coast Tours
? What is included in the tour price? | reading.detail |
* A meal
- Hotel pickup
- Souvenir photos
- Dinner on the island
= Bao gồm bữa trưa.
? How many adult tickets will Ms. Ford most likely need? | reading.cross_reference |
* Three
- Two
- Four
- One
= Trẻ 14 tuổi không còn dưới 12 → tính vé người lớn.
? Why is Ms. Ford concerned? | reading.reason |
* Her child is not a strong swimmer.
- The tour is too expensive.
- She gets seasick.
- The tour is too long.
= Con nhỏ bơi chưa tốt.
? What is indicated about July 18? | reading.detail |
* The tour will leave later than usual.
- The tour will be canceled.
- The price will be higher.
- The tour will depart from a different pier.
= Khởi hành lúc 9 giờ.
? How can Ms. Ford get a lower price? | reading.cross_reference |
* By booking online
- By paying in cash
- By joining a group
- By traveling on a weekday
= Đặt trực tuyến giảm 10%.

@f4_p7_15 p=7 d=5 t=office u=TEST
# email | To: Facilities Team | From: Jordan Blake | Date: January 8 | Subject: Office furniture
Hi team,

Our department is growing, and we will have four new employees starting on February 3. We'll need four desks and four chairs. If possible, we'd like adjustable desks, since several employees have asked for them. Please keep the total under $3,000.

Thanks,
Jordan
# form | Supplier Quote
Office Plus — Quote for Jordan Blake
Standard desk — $320 each
Adjustable desk — $540 each
Basic chair — $95 each
Ergonomic chair — $210 each
Delivery: 2 weeks from order date
# email | To: Jordan Blake | From: Carmen Diaz, Facilities | Date: January 10 | Subject: RE: Office furniture
Hi Jordan,

I've ordered four adjustable desks and four basic chairs, which keeps us within your budget. The furniture should arrive about a week before your new staff start. I'll arrange for it to be assembled the day after delivery.

Carmen
? Why does Mr. Blake need furniture? | reading.reason |
* New staff are joining his team.
- Old furniture is broken.
- His department is moving.
- A client is visiting.
= Bốn nhân viên mới.
? What did some employees request? | reading.detail |
* Desks that can be adjusted
- Larger offices
- New computers
- Ergonomic chairs
= Bàn có thể điều chỉnh.
? How much will the order most likely cost? | reading.cross_reference |
* $2,540
- $2,000
- $3,000
- $3,320
= 4 × 540 + 4 × 95 = 2,160 + 380 = 2,540.
? Why did Ms. Diaz choose basic chairs? | reading.inference |
* To stay within the budget
- Because they are more comfortable
- Because ergonomic chairs were unavailable
- To get faster delivery
= Ghế ergonomic sẽ vượt $3,000.
? When will the furniture most likely be delivered? | reading.cross_reference |
* Around January 27
- Around January 10
- Around February 3
- Around February 10
= Đến khoảng một tuần trước 3/2.
