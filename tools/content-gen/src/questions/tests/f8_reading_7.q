// Full test 8 — Part 7 (29 single-passage + 25 multiple-passage questions). TEST usage.
@f8_p7_01 p=7 d=2 t=office u=TEST
# notice | Notice
Recycling Reminder

Please remember to separate paper and plastic in the recycling bins located on each floor. Batteries and ink cartridges should be taken to the collection box in the mail room. Thank you for helping us keep our office green!

— Green Office Team
? What is the purpose of the notice? | reading.purpose |
* To remind staff about recycling
- To announce new recycling bins
- To request office supplies
- To report a problem
= Nhắc phân loại rác tái chế.
? Where should batteries be taken? | reading.detail |
* To the mail room
- To each floor
- To the front desk
- To the parking lot
= Hộp thu gom ở phòng thư.

@f8_p7_02 p=7 d=3 t=travel u=TEST
# text_message | Text message chain
Paula Diaz [7:05 A.M.]: Hi Jim, my flight to Denver was canceled because of snow.
Jim Carter [7:07 A.M.]: Oh no. Will you miss the client meeting this afternoon?
Paula Diaz [7:08 A.M.]: Probably. The next flight isn't until 6 P.M.
Jim Carter [7:10 A.M.]: Let's ask the client if we can do it by video call instead.
Paula Diaz [7:11 A.M.]: Good idea. I'll e-mail them now.
? What problem does Ms. Diaz report? | reading.problem |
* Her travel plans were disrupted by weather.
- She missed a client meeting yesterday.
- Her flight was moved to the morning.
- She lost her ticket.
= Chuyến bay bị huỷ vì tuyết.
? At 7:08 A.M., what does Ms. Diaz mean when she writes, "Probably"? | reading.implied_meaning | implied_meaning | r=1
* She does not expect to arrive in time for a meeting.
- She will probably cancel her trip.
- She thinks the snow will stop soon.
- She is not sure where the meeting is.
= Trả lời câu "Will you miss the client meeting this afternoon?" và chuyến tiếp theo 6 giờ tối → nhiều khả năng lỡ cuộc họp.

@f8_p7_03 p=7 d=2 t=retail u=TEST
# advertisement | Advertisement
FitLife Gym — New Year Offer!
Join in January and pay no sign-up fee.
Monthly membership: $35
Includes access to all classes and the swimming pool.
Free personal training session for new members.
Visit us at 22 Oak Street or call 555-0127.
? What is offered to people who join in January? | reading.detail |
* No sign-up fee
- A free month
- A discount on classes
- A free towel
= Miễn phí đăng ký.
? What is included in the membership? | reading.detail |
* Pool access
- Free meals
- Parking
- A locker
= Lớp học và hồ bơi.

@f8_p7_04 p=7 d=3 t=finance u=TEST
# email | To: Alex Turner | From: Riverview Apartments | Date: September 25 | Subject: Rent increase
Dear Mr. Turner,

We are writing to inform you that, beginning November 1, the monthly rent for your apartment will increase from $1,200 to $1,260. This increase is due to rising maintenance and property tax costs.

As a valued tenant, you may lock in the current rate for one more month if you sign a new one-year lease by October 15.

Please contact the management office if you have any questions.

Riverview Apartments
? What is the purpose of the e-mail? | reading.purpose |
* To announce a rent increase
- To request a payment
- To offer a new apartment
- To report a maintenance issue
= Thông báo tăng tiền thuê.
? What reason is given for the change? | reading.reason |
* Higher costs
- New facilities
- A new owner
- Increased demand
= Chi phí bảo trì và thuế tăng.
? What can Mr. Turner do to delay the increase? | reading.detail |
* Sign a new lease early
- Pay three months in advance
- Move to a smaller unit
- Contact his bank
= Ký hợp đồng mới trước 15/10.

@f8_p7_05 p=7 d=4 t=events u=TEST
# form | Event Registration
Spring Gardening Workshop — Registration Form
Name: Helen Brooks
Session: Saturday, April 12, 10 A.M.–12 P.M.
Number of participants: 2
Fee: $25 per person
Payment method: Credit card
Special requests: One participant uses a wheelchair. Please ensure easy access.
? When will the workshop take place? | reading.detail |
* In the morning
- In the afternoon
- In the evening
- All day
= 10 giờ–12 giờ trưa thứ Bảy.
? What was the total fee? | reading.detail | word_repeat
* $50
- $25
- $12
- $10
= 2 người × $25. C, D lặp số "12", "10" trong giờ học.
? What is suggested about one of the participants? | reading.inference | inference
* He or she has limited mobility.
- He or she is a professional gardener.
- He or she will pay in cash.
- He or she will arrive late.
= Một người dùng xe lăn.

@f8_p7_06 p=7 d=3 t=technology u=TEST
# article | Tech News
Nova Phones Unveils New Model

Nova Phones introduced its latest smartphone, the Nova 9, at a press event in San Francisco on Wednesday. The new phone features a larger screen, a longer-lasting battery, and an improved camera that takes clearer photos in low light.

The Nova 9 will be available in stores on October 1, with prices starting at $699. Customers who pre-order before September 20 will receive a free protective case.
? What is the article mainly about? | reading.main_idea |
* A new phone
- A camera company
- A press event location
- A technology conference
= Điện thoại mới.
? What is NOT mentioned as a feature of the Nova 9? | reading.not_true |
* Water resistance
- A bigger screen
- Better battery life
- An improved camera
= Không nhắc chống nước.
? The word "features" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* includes
- stars
- describes
- resembles
= "The new phone features a larger screen..." → điện thoại có (bao gồm) màn hình lớn hơn → includes.

@f8_p7_07 p=7 d=3 t=dining u=TEST
# review | Restaurant Review
Sakura Garden ★★★★★
By Jenna Moore

Sakura Garden is the best Japanese restaurant I've visited in years. — [1] — The sushi was incredibly fresh, and the chef explained each dish to us. — [2] — Prices are a bit high, but the quality makes it worthwhile. — [3] — The restaurant is small, with only ten tables, so reservations are a must, especially on weekends. — [4] —
? What does Ms. Moore say about the food? | reading.detail |
* It was very fresh.
- It was too spicy.
- It was cheap.
- It was served slowly.
= Sushi rất tươi.
? What did the chef do? | reading.detail |
* Described the dishes
- Offered a free dessert
- Gave a cooking lesson
- Took the order
= Giải thích từng món.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "In fact, when I called on a Friday, the earliest table available was the following Tuesday." | reading.sentence_insertion | sentence_insert | r=1
* [4]
- [1]
- [2]
- [3]
= "In fact" nhấn mạnh ý ngay trước [4]: "reservations are a must, especially on weekends".

@f8_p7_08 p=7 d=5 t=hr u=TEST
# email | To: All Staff | From: Patricia Hill | Date: January 10 | Subject: Mentoring program
Dear colleagues,

I'm pleased to announce the launch of our new mentoring program. — [1] — The program will pair experienced employees with newer staff members to share knowledge and support career growth.

Mentors and mentees will meet once a month for one year. — [2] — Meetings can be held in person or online, depending on each pair's preference.

If you would like to participate as a mentor or mentee, please complete the online form by January 31. — [3] — Pairs will be announced in mid-February.

— [4] — We hope many of you will take advantage of this opportunity.

Patricia Hill
Human Resources Director
? What is the purpose of the e-mail? | reading.purpose |
* To invite staff to join a new initiative
- To announce employee promotions
- To introduce a new HR director
- To schedule a training workshop
= Chương trình cố vấn mới.
? What is NOT stated about the program? | reading.not_true | not_mentioned
* Participants will receive a bonus.
- It lasts one year.
- Meetings can take place online.
- Pairs meet once a month.
= Có: 1 năm, mỗi tháng, trực tiếp hoặc trực tuyến. Không nói tiền thưởng.
? What must interested employees do by January 31? | reading.detail | time_shift
* Fill out a form
- Meet their mentor
- Attend an information session
- Choose a mentee
= Hạn điền đơn 31/1; ghép cặp giữa tháng Hai.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Participation is voluntary." | reading.sentence_insertion | sentence_insert
* [4]
- [1]
- [2]
- [3]
= Câu ngay sau là "We hope many of you will take advantage" — hợp với ý tự nguyện.

@f8_p7_09 p=7 d=4 t=transportation u=TEST
# notice | Service Announcement
Metro City Bike Share — Winter Changes

From December 1 to February 28:
• Bike stations in parks will be closed.
• Stations downtown will remain open from 6 A.M. to 10 P.M.
• Monthly passes will be reduced from $20 to $12.
• Electric bikes will not be available due to battery performance in cold weather.
Full service will resume on March 1. Check our app for station updates.
? What is the notice mainly about? | reading.main_idea |
* Seasonal service changes
- A new bike station
- A price increase
- A safety campaign
= Thay đổi dịch vụ mùa đông.
? What will happen to monthly passes? | reading.detail |
* They will cost less.
- They will be canceled.
- They will include electric bikes.
- They will be sold only online.
= Giảm từ $20 xuống $12.
? Why will electric bikes be unavailable? | reading.reason |
* Batteries work poorly in the cold.
- They are being repaired.
- They are too expensive.
- Riders prefer regular bikes.
= Pin kém khi lạnh.
? How can users get updates? | reading.detail |
* Through an app
- By calling a hotline
- At city hall
- In the newspaper
= Kiểm tra trên ứng dụng.

@f8_p7_10 p=7 d=4 t=office u=TEST
# text_message | Online chat discussion
Mike Owens [2:00 P.M.]: The quarterly report is due to the director tomorrow at 9 A.M. How are we doing?
Lena Park [2:02 P.M.]: I've finished the sales section.
Tom Reid [2:03 P.M.]: I'm still waiting for the budget figures from accounting.
Mike Owens [2:04 P.M.]: Can you call them? We can't wait much longer.
Tom Reid [2:10 P.M.]: Just called. They'll send the numbers by 4.
Lena Park [2:11 P.M.]: I can help put everything together after that.
? What are the speakers working on? | reading.main_idea |
* A report
- A budget meeting
- A sales presentation
- A client proposal
= Báo cáo quý.
? At 2:04 P.M., what does Mr. Owens mean when he writes, "We can't wait much longer"? | reading.implied_meaning |
* The deadline is close.
- The director is waiting outside.
- He wants to leave early.
- Accounting is closed.
= Hạn chót gần.
? What does Ms. Park offer to do? | reading.offer |
* Help combine the sections
- Call accounting
- Present the report
- Ask for an extension
= Giúp tổng hợp.

// Multiple passages
@f8_p7_11 p=7 d=4 t=retail u=TEST
# advertisement | Advertisement
HomeMart — Furniture Clearance
All sofas: 30% off
Dining tables: 25% off
Office chairs: 40% off
Sale ends Sunday, May 18.
Delivery available for $50. Free delivery on purchases over $800.
# email | To: customercare@homemart.com | From: Jason Lee | Date: May 20 | Subject: Recent purchase
Hello,

On May 17, I bought a sofa during your clearance sale. The original price was $1,000. However, I just noticed that I was charged a $50 delivery fee. I believe my purchase should have qualified for free delivery.

Could you please refund the fee?

Jason Lee
? What item has the largest discount? | reading.detail |
* Office chairs
- Sofas
- Dining tables
- Beds
= 40%.
? How much did Mr. Lee most likely pay for the sofa? | reading.cross_reference |
* $700
- $1,000
- $750
- $600
= Giảm 30% từ $1,000.
? Why does Mr. Lee think he should not have paid for delivery? | reading.cross_reference |
* He believes his purchase was over $800.
- He picked up the sofa himself.
- He is a store member.
- The sofa arrived late.
= Ông ấy dựa vào giá gốc $1,000 (trên mức $800).
? In the e-mail, the word "qualified" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* been eligible
- been trained
- been tested
- been limited
= "my purchase should have qualified for free delivery" → đơn hàng lẽ ra đủ điều kiện được giao miễn phí → been eligible.
? What is suggested about Mr. Lee's request? | reading.inference |
* It may not be accepted.
- It has already been approved.
- It was sent to the wrong store.
- It was made before the sale.
= Giá sau giảm $700 dưới mức $800.

@f8_p7_12 p=7 d=5 t=hr u=TEST
# notice | Job Posting
Clearwater Hotel — Night Auditor
Schedule: 11 P.M.–7 A.M., five nights per week
Duties: checking guests in late at night, balancing daily accounts, and preparing financial reports.
Requirements: experience in accounting or hotel front desk work; attention to detail.
Benefits: night shift pay bonus of $3/hour, free meals during shifts.
Apply online at clearwaterhotel.com/jobs.
# email | To: hiring@clearwaterhotel.com | From: Maria Gomez | Date: July 2 | Subject: Night Auditor position
Dear Hiring Manager,

I am interested in the night auditor position. I have worked as a bookkeeper for a small company for four years, where I handle daily accounts and monthly reports. I've never worked at a hotel, but I enjoy helping people and learn quickly.

Night shifts suit me well because I take college courses during the day.

Maria Gomez
? What is one responsibility of the position? | reading.detail | word_repeat
* Producing reports on finances
- Teaching accounting courses
- Serving meals to guests
- Training front desk staff
= "preparing financial reports". C lặp "meals" (phúc lợi).
? In the e-mail, the word "handle" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* manage
- lift
- hold
- sell
= "where I handle daily accounts and monthly reports" → phụ trách sổ sách hằng ngày → manage.
? Which requirement does Ms. Gomez meet? | reading.cross_reference | cross_reference
* Experience in a financial role
- Experience at a hotel front desk
- A degree in accounting
- Availability on weekends
= Bốn năm làm kế toán sổ sách; yêu cầu là kế toán HOẶC lễ tân.
? Why does Ms. Gomez mention her college courses? | reading.reason | inference
* To explain why the hours are convenient for her
- To show that she has studied hotel management
- To ask for help paying for classes
- To request a day shift
= "Night shifts suit me well because I take college courses during the day."
? What is true about Ms. Gomez? | reading.inference | word_repeat
* She would be new to the hotel industry.
- She manages a small company.
- She works night shifts now.
- She prepares monthly reports at a hotel.
= "I've never worked at a hotel". D lặp "monthly reports" nhưng ở công ty nhỏ.

@f8_p7_13 p=7 d=5 t=events u=TEST
# notice | Festival Program
Northfield Food Festival — Saturday, August 23
11:00 A.M. — Opening and welcome
12:00 P.M. — Cooking demonstration: Chef Amy Lin
2:00 P.M. — Baking contest
4:00 P.M. — Live music: The River Band
6:00 P.M. — Festival closes
Admission: $10 (children under 12 free)
# email | To: Festival Organizers | From: Amy Lin | Date: August 18 | Subject: My demonstration
Hello,

I'm very excited about the festival. However, I have just learned that my restaurant is hosting a private event until 1 P.M. that day. Would it be possible to move my demonstration to later in the afternoon?

Amy Lin
# email | To: Amy Lin | From: Festival Organizers | Date: August 19 | Subject: RE: My demonstration
Hi Amy,

No problem. We've switched your demonstration with the baking contest. We'll update the program online today.

Thanks,
Kevin
? What will happen at 4:00 P.M.? | reading.detail |
* A musical performance
- A baking contest
- A cooking demonstration
- The festival opening
= Nhạc sống.
? Who can attend the festival for free? | reading.detail |
* Young children
- Chefs
- Senior citizens
- Local residents
= Trẻ dưới 12 tuổi.
? Why did Ms. Lin write to the organizers? | reading.purpose |
* To request a schedule change
- To cancel her appearance
- To ask about admission
- To enter a contest
= Xin dời giờ.
? What time will Ms. Lin's demonstration most likely start? | reading.cross_reference |
* 2:00 P.M.
- 12:00 P.M.
- 4:00 P.M.
- 11:00 A.M.
= Đổi chỗ với cuộc thi làm bánh 2 giờ.
? What will the organizers do? | reading.detail |
* Update the online program
- Print new tickets
- Contact the band
- Cancel the contest
= Cập nhật chương trình.

@f8_p7_14 p=7 d=5 t=travel u=TEST
# email | To: Sunset Tours | From: Rachel Adams | Date: April 2 | Subject: Tour inquiry
Hello,

I'm interested in a day tour for my family (two adults and one child, age 7) during our stay in Hawaii from May 10 to 15. We'd prefer a tour that includes snorkeling. Could you send me information?

Rachel Adams
# form | Tour Options
Sunset Tours — Day Tours
Island Explorer — 8 hours — includes lunch and hiking — Adult $120 / Child $60
Ocean Adventure — 6 hours — includes snorkeling and lunch — Adult $150 / Child $75
Sunset Cruise — 3 hours — includes dinner — Adult $90 / Child $45
Volcano Trek — 10 hours — includes hiking — Adult $180 / Child $90 (ages 12+)
Children under 5 travel free on all tours.
# email | To: Rachel Adams | From: Sunset Tours | Date: April 3 | Subject: RE: Tour inquiry
Dear Ms. Adams,

Thank you for your interest. Based on your request, I recommend the tour that matches your interest. It runs on May 11 and May 13 during your stay. Please let us know your preferred date.

Sunset Tours
? What does Ms. Adams want in a tour? | reading.request |
* Snorkeling
- Hiking
- Dinner
- A boat cruise
= Lặn biển.
? Which tour is not suitable for Ms. Adams's child? | reading.cross_reference |
* Volcano Trek
- Island Explorer
- Ocean Adventure
- Sunset Cruise
= Chỉ cho 12 tuổi trở lên.
? Which tour does Sunset Tours most likely recommend? | reading.cross_reference |
* Ocean Adventure
- Island Explorer
- Sunset Cruise
- Volcano Trek
= Có lặn biển.
? How much will the recommended tour cost for Ms. Adams's family? | reading.cross_reference |
* $375
- $300
- $450
- $225
= 150 × 2 + 75.
? What is Ms. Adams asked to do? | reading.request |
* Choose a date
- Pay a deposit
- Fill out a form
- Call the office
= Chọn ngày.

@f8_p7_15 p=7 d=5 t=office u=TEST
# email | To: Office Manager | From: Gary Hunt | Date: March 5 | Subject: Laptops
Hi,

Our sales team needs five new laptops by April 1. They must be lightweight (under 1.5 kg) since the team travels often. Our budget is $6,000 in total.

Thanks,
Gary
# form | Laptop Quote
TechSource — Laptop Options
Model — Weight — Price per unit
ProBook X — 1.2 kg — $1,300
AirLite 5 — 1.1 kg — $1,150
WorkMate 3 — 1.8 kg — $900
UltraNote — 1.4 kg — $1,250
Delivery: 7–10 business days
# email | To: Gary Hunt | From: Nora Kim, Office Manager | Date: March 7 | Subject: RE: Laptops
Hi Gary,

I've ordered five laptops of the lightest model, which also fits within your budget. They should arrive well before April 1. I'll let you know when they're delivered.

Nora
? Why must the laptops be lightweight? | reading.reason |
* The team travels frequently.
- The office is small.
- Shipping costs are high.
- The team works from home.
= Đội hay đi công tác.
? Which model does not meet the weight requirement? | reading.cross_reference |
* WorkMate 3
- ProBook X
- AirLite 5
- UltraNote
= 1.8 kg > 1.5 kg.
? Which model did Ms. Kim order? | reading.cross_reference |
* AirLite 5
- ProBook X
- WorkMate 3
- UltraNote
= Nhẹ nhất 1.1 kg.
? What will be the total cost of the order? | reading.cross_reference |
* $5,750
- $6,500
- $6,250
- $4,500
= 5 × 1,150.
? Which model would have exceeded the budget? | reading.cross_reference |
* ProBook X
- AirLite 5
- WorkMate 3
- UltraNote
= 5 × 1,300 = 6,500 > 6,000.
