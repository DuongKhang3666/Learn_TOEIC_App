// Full test 3 — Part 7 (29 single-passage + 25 multiple-passage questions). TEST usage.
@f3_p7_01 p=7 d=2 t=facilities u=TEST
# notice | Notice
Water Shut-Off

Water service to the Harmon Building will be turned off on Wednesday, October 8, from 1 P.M. to 3 P.M. while pipes on the fourth floor are replaced. Restrooms will not be available during this time. Bottled water will be provided in the lobby.

— Building Management
? Why will the water be turned off? | reading.purpose |
* So that pipes can be replaced
- So that the lobby can be cleaned
- Because of a water shortage
- Because of a city inspection
= "while pipes on the fourth floor are replaced".
? What will be available in the lobby? | reading.detail |
* Drinking water
- Portable restrooms
- Free snacks
- Maintenance forms
= "Bottled water will be provided in the lobby."
~ shut-off, bottled

@f3_p7_02 p=7 d=3 t=office u=TEST
# text_message | Text message chain
Owen Price [9:42 A.M.]: Hi Mia, I'm stuck in traffic on Route 5. There's an accident ahead.
Mia Torres [9:43 A.M.]: Oh no. The client presentation starts at 10:30.
Owen Price [9:44 A.M.]: I know. Could you set up the projector and hand out the brochures if I'm not there?
Mia Torres [9:45 A.M.]: No problem. I've got it.
? Why is Mr. Price writing? | reading.purpose | word_repeat
* To warn that he might not arrive on time
- To report that he was in an accident
- To ask Ms. Torres to reschedule a presentation
- To request a different route to the client's office
= Kẹt xe vì tai nạn phía trước → có thể trễ. B lặp "accident" nhưng ông không gặp tai nạn.
? At 9:45 A.M., what does Ms. Torres mean when she writes, "I've got it"? | reading.implied_meaning | implied_meaning
* She will handle some tasks for Mr. Price.
- She has received the brochures from the client.
- She knows how to avoid the traffic.
- She already bought a new projector.
= Trả lời lời nhờ chuẩn bị máy chiếu và phát tài liệu.

@f3_p7_03 p=7 d=2 t=retail u=TEST
# advertisement | Advertisement
Bright Smile Dental Clinic

Now accepting new patients! Our friendly team offers cleanings, fillings, and teeth whitening. We are open evenings until 8 P.M. and Saturdays from 9 A.M. to 1 P.M.

New patients receive a free checkup in November. Call 555-0143 to book your visit.
? What is being advertised? | reading.main_idea |
* A dental clinic
- A pharmacy
- A beauty salon
- A health insurance plan
= Phòng khám nha khoa.
? What is offered to new patients? | reading.detail |
* A free examination
- A discount on whitening
- A free toothbrush
- Evening parking
= "free checkup in November".

@f3_p7_04 p=7 d=3 t=hr u=TEST
# email | To: Daniel Moore | From: Rachel Kim | Date: March 3 | Subject: Interview
Dear Mr. Moore,

Thank you for applying for the position of graphic designer at Lumen Studios. We were impressed by your portfolio and would like to invite you to an interview on Tuesday, March 11, at 2 P.M.

The interview will last about one hour and will include a short design exercise. Please bring a laptop with your preferred design software installed.

Kindly reply by Friday to confirm your attendance.

Best regards,
Rachel Kim
Human Resources Manager
? Why was the e-mail sent? | reading.purpose |
* To schedule an interview
- To offer a job
- To request a portfolio
- To reject an application
= Mời phỏng vấn.
? What will happen during the interview? | reading.detail |
* Mr. Moore will complete a task.
- Mr. Moore will meet the clients.
- Mr. Moore will receive a laptop.
- Mr. Moore will sign a contract.
= "include a short design exercise".
? What is Mr. Moore asked to do by Friday? | reading.request |
* Confirm that he will attend
- Send his portfolio
- Install new software
- Call Ms. Kim
= "reply by Friday to confirm your attendance".

@f3_p7_05 p=7 d=4 t=travel u=TEST
# form | Hotel Feedback Form
Seaview Inn — Guest Comments
Name: Alicia Grant
Dates of stay: July 2–5
Room: 308

Overall, I enjoyed my stay. The room was clean and the view of the ocean was beautiful. However, the air conditioner was very noisy at night, and I had trouble sleeping. When I mentioned it at the front desk, the staff moved me to another room right away, which I appreciated. The breakfast buffet had plenty of choices. I would stay here again.
? How many nights did Ms. Grant spend at the inn? | reading.detail | word_repeat
* Three
- Two
- Four
- Five
= 2–5 tháng 7 = ba đêm. D lặp số "5" trong ngày trả phòng.
? What problem did Ms. Grant report? | reading.problem | word_repeat
* A device in her room disturbed her sleep.
- Her room did not have an ocean view.
- The front desk was closed at night.
- The breakfast buffet had few choices.
= Máy lạnh ồn ban đêm. B, C, D lặp "ocean view", "front desk", "breakfast buffet" nhưng ngược nội dung.
? What is suggested about the staff at Seaview Inn? | reading.inference | inference
* They solved Ms. Grant's problem without delay.
- They fixed the air conditioner the next morning.
- They gave Ms. Grant a discount on her stay.
- They recommended a room on another floor.
= "moved me to another room right away". B sai: họ đổi phòng chứ không sửa máy.

@f3_p7_06 p=7 d=3 t=technology u=TEST
# article | Tech Brief
Lockridge Software announced on Monday that it will release a new version of its project management app, TaskFlow, next month. The update will include a calendar that syncs automatically with e-mail programs and a feature that lets teams chat inside each project.

Current users will receive the update at no cost. New customers can try the app free for 60 days. "We listened to what our customers asked for," said CEO Maria Duval.
? What is the article mainly about? | reading.main_idea |
* A software update
- A company merger
- A new e-mail program
- A change in leadership
= Phiên bản mới của ứng dụng TaskFlow.
? What is NOT mentioned as a new feature? | reading.not_true |
* Video conferencing
- An automatic calendar
- A chat function
- Synchronization with e-mail
= Không nhắc đến gọi video.
? What can new customers do? | reading.detail |
* Use the app for free for a period
- Get a discount on hardware
- Attend a training session
- Meet with the CEO
= Dùng thử miễn phí 60 ngày.

@f3_p7_07 p=7 d=3 t=dining u=TEST
# review | Restaurant Review
Olive & Thyme ★★★★☆
By Martin Hughes

I visited Olive & Thyme last Friday with two colleagues. The restaurant, which opened in April, serves Mediterranean dishes made with local ingredients. The grilled fish was excellent, and the portions were generous. The only disappointment was the dessert menu, which offered just two choices. Service was friendly, though the restaurant was crowded and we waited twenty minutes for a table despite having a reservation. I recommend booking an early table.
? What does Mr. Hughes say about the food? | reading.detail |
* The main dish was very good.
- The portions were small.
- The fish was overcooked.
- The ingredients were imported.
= "The grilled fish was excellent".
? The word "serves" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* offers
- assists
- works for
- satisfies
= "The restaurant... serves Mediterranean dishes" → nhà hàng phục vụ (có) các món Địa Trung Hải → offers.
? What is suggested about the restaurant? | reading.inference |
* It is popular.
- It is closing soon.
- It does not take reservations.
- It opened several years ago.
= Đông khách, phải chờ dù đã đặt bàn.

@f3_p7_08 p=7 d=5 t=manufacturing u=TEST
# article | Business News
Harlow Textiles to Open Second Factory

Harlow Textiles, a maker of cotton fabrics based in Greenville, announced plans yesterday to open a second factory in nearby Marston. The new plant is expected to create 250 jobs when it opens next fall. — [1] —

Company president Ian Harlow said demand for the firm's organic cotton products has doubled over the past three years. — [2] — "Our Greenville factory is running at full capacity, and we simply cannot keep up," he said.

The Marston site was chosen because of its access to the railway and lower land costs. — [3] — Hiring will begin in the spring, and the company plans to hold a job fair at the Marston Community Center in March. — [4] —
? What is the article mainly about? | reading.main_idea | word_repeat
* A manufacturer's plan to increase production capacity
- A new railway connecting Greenville and Marston
- The opening of a community center in Marston
- The sale of a textile company
= Mở nhà máy thứ hai. B, C lặp "railway", "Community Center".
? According to Mr. Harlow, why is a second factory needed? | reading.reason | word_repeat
* The current facility cannot meet demand.
- The Greenville factory is being closed.
- Land costs in Greenville have doubled.
- The company plans to stop making organic products.
= "running at full capacity, and we simply cannot keep up". C lặp "doubled" — đó là nhu cầu.
? What is NOT mentioned as an advantage of the Marston site? | reading.not_true | not_mentioned
* A supply of experienced workers
- Being close to a rail line
- Cheaper land
- Its location near Greenville
= Bài nêu "access to the railway", "lower land costs", "nearby Marston"; không nói về lao động có kinh nghiệm.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Applicants with experience operating textile machinery are especially encouraged to attend." | reading.sentence_insertion | sentence_insert
* [4]
- [1]
- [2]
- [3]
= "attend" chỉ hội chợ việc làm ở câu ngay trước [4].

@f3_p7_09 p=7 d=4 t=office u=TEST
# email | To: All Staff | From: Paul Jensen | Date: September 9 | Subject: Recycling program
Dear colleagues,

Beginning on September 15, our office will introduce a new recycling program. — [1] — Separate bins for paper, plastic, and cans will be placed in every kitchen and near each printer. Please do not put food waste in these bins. — [2] —

To encourage participation, the department that recycles the most by the end of November will win a team lunch. — [3] — Each bin will be weighed every Friday, and results will be posted on the bulletin board. — [4] —

If you have questions, please contact Nadia Shaw in the facilities office.

Thank you,
Paul Jensen
Office Manager
? What is the purpose of the e-mail? | reading.purpose |
* To introduce a new program
- To announce a team lunch
- To report a cleaning problem
- To request new printers
= Giới thiệu chương trình tái chế.
? Where will the bins be placed? | reading.detail |
* Near printers
- At the main entrance
- In each meeting room
- In the parking area
= "in every kitchen and near each printer".
? How will results be shared? | reading.detail |
* On a bulletin board
- By e-mail
- At a staff meeting
- On the company Web site
= "results will be posted on the bulletin board".
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Instead, it should go in the green containers that are already in each kitchen." | reading.sentence_insertion | sentence_insert | r=1
* [2]
- [1]
- [3]
- [4]
= "Instead" nối với câu ngay trước [2]: "Please do not put food waste in these bins" → rác thực phẩm bỏ vào thùng xanh.

@f3_p7_10 p=7 d=4 t=events u=TEST
# text_message | Online chat discussion
Brenda Wu [3:10 P.M.]: The venue just called. The ballroom we booked for the awards dinner has a water leak.
Carlos Ruiz [3:11 P.M.]: That's bad. The dinner is only ten days away.
Brenda Wu [3:12 P.M.]: They offered us the Garden Terrace instead, at the same price.
Hannah Lee [3:14 P.M.]: The terrace holds fewer people, though. We have 140 guests.
Brenda Wu [3:15 P.M.]: They said it can fit 150 if we use round tables.
Carlos Ruiz [3:16 P.M.]: Then let's take it. Hannah, can you update the invitations with the new room?
Hannah Lee [3:17 P.M.]: Will do.
? What problem does Ms. Wu report? | reading.problem |
* A room has been damaged.
- A dinner was canceled.
- The price has increased.
- Some guests cannot attend.
= Phòng tiệc bị rò nước.
? Why is Ms. Lee concerned about the Garden Terrace? | reading.reason |
* It may not be large enough.
- It is too expensive.
- It is outdoors.
- It is far from the hotel.
= Sức chứa ít hơn.
? At 3:17 P.M., what does Ms. Lee mean when she writes, "Will do"? | reading.implied_meaning |
* She will revise the invitations.
- She will visit the venue.
- She will order round tables.
- She will call the guests.
= Đồng ý cập nhật thiệp mời.

// Multiple passages
@f3_p7_11 p=7 d=4 t=retail u=TEST
# advertisement | Advertisement
Cityline Bikes — Spring Sale
All week, March 10–16!
• Mountain bikes: 25% off
• City bikes: 15% off
• Helmets and locks: buy one, get one free
Free basic tune-up with every bike purchase.
Visit our store at 88 Harbor Road or shop online at citylinebikes.com.
# email | To: customerservice@citylinebikes.com | From: Ethan Ross | Date: March 18 | Subject: My recent purchase
Hello,

On March 14, I bought a city bike at your Harbor Road store during the spring sale. I was told I could get a free tune-up, but when I brought the bike in yesterday, the employee said the offer had ended.

I would appreciate it if you could look into this. I still have my receipt.

Ethan Ross
? What is NOT included in the sale? | reading.not_true |
* Discounts on clothing
- Lower prices on mountain bikes
- A free item with a helmet
- A free service with a bike
= Không nhắc đến quần áo.
? How much of a discount did Mr. Ross most likely receive? | reading.cross_reference |
* 15 percent
- 25 percent
- 50 percent
- None
= Mua xe city bike → giảm 15%.
? Why did Mr. Ross write the e-mail? | reading.purpose |
* To complain about a service being refused
- To return a bicycle
- To ask about store hours
- To order a helmet
= Bị từ chối bảo dưỡng miễn phí.
? When did Mr. Ross visit the store for the second time? | reading.detail |
* On March 17
- On March 14
- On March 16
- On March 18
= E-mail ngày 18, "yesterday" → 17.
? What does Mr. Ross mention he has? | reading.detail |
* Proof of purchase
- A warranty card
- A store coupon
- A membership card
= "I still have my receipt."

@f3_p7_12 p=7 d=5 t=hr u=TEST
# notice | Job Posting
Westbrook Medical Center — Administrative Assistant
Full-time, Monday to Friday
Duties: scheduling appointments, answering phones, and updating patient records.
Requirements: at least two years of office experience; strong computer skills. Experience in a medical setting is preferred but not required.
To apply, send a résumé and cover letter to jobs@westbrookmed.org by April 30.
# email | To: jobs@westbrookmed.org | From: Sofia Bennett | Date: April 22 | Subject: Administrative Assistant application
Dear Hiring Manager,

I am writing to apply for the administrative assistant position. For the past three years, I have worked as a receptionist at a law firm, where I manage the calendars of five attorneys and greet clients.

Although I have not worked in a hospital or clinic, I am a fast learner and am comfortable with many software programs. My résumé is attached.

I am available to start in June.

Sincerely,
Sofia Bennett
? What is one responsibility of the advertised job? | reading.detail | word_repeat
* Maintaining patient information
- Greeting clients at a law firm
- Managing attorneys' calendars
- Teaching staff to use software
= "updating patient records". B, C là việc hiện tại của Ms. Bennett.
? What is indicated about the position? | reading.inference | inference
* Candidates without hospital experience may apply.
- It requires work on some weekends.
- Applications must be delivered by hand.
- It begins in June.
= "preferred but not required". D lặp "June" — đó là ngày Ms. Bennett có thể bắt đầu.
? What is suggested about Ms. Bennett? | reading.inference | word_repeat
* She is used to supporting several people at once.
- She has worked in a clinic before.
- She has applied for jobs at Westbrook before.
- She is currently studying medicine.
= Quản lý lịch cho năm luật sư. B sai: "I have not worked in a hospital or clinic".
? Which requirement of the position does Ms. Bennett clearly meet? | reading.cross_reference | cross_reference
* The minimum amount of office experience
- The preferred medical background
- The full-time weekend schedule
- The April 30 start date
= Ba năm lễ tân ≥ "at least two years of office experience" (phải đọc cả hai văn bản).
? In the notice, the word "strong" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* advanced
- heavy
- loud
- healthy
= "strong computer skills" = kỹ năng máy tính tốt → advanced.

@f3_p7_13 p=7 d=5 t=events u=TEST
# notice | Program
Hillcrest Business Forum — Saturday, May 24
9:00 A.M.  Opening remarks — Mayor Ellen Park
9:30 A.M.  "Growing a Small Business Online" — Victor Lin
11:00 A.M.  "Managing Cash Flow" — Grace Obi
12:30 P.M.  Lunch
1:30 P.M.  Panel: Hiring Your First Employees
3:00 P.M.  Networking session
Tickets: $40 (includes lunch). Members of the Hillcrest Chamber of Commerce pay $25.
# email | To: Forum Organizers | From: Grace Obi | Date: May 19 | Subject: Schedule change
Hello,

I'm afraid I have a family commitment on the morning of May 24. Would it be possible to move my talk to the afternoon? I could take the 1:30 slot if the panel can move to 11:00.

Best,
Grace
# email | To: Grace Obi | From: Tom Fisher | Date: May 20 | Subject: RE: Schedule change
Hi Grace,

No problem. I spoke with the panel members, and they're happy to switch. I'll update the online program today. See you on the 24th.

Tom
? Who will speak first at the forum? | reading.detail |
* A city official
- Victor Lin
- Grace Obi
- Tom Fisher
= Thị trưởng Ellen Park phát biểu khai mạc.
? What is indicated about tickets? | reading.inference |
* They cost less for some people.
- They do not include food.
- They must be bought in advance.
- They are sold only online.
= Thành viên Phòng thương mại trả $25.
? Why did Ms. Obi write to the organizers? | reading.purpose |
* To change the time of her talk
- To cancel her participation
- To request a ticket
- To join the panel
= Xin dời bài nói sang buổi chiều.
? At what time will Ms. Obi most likely speak? | reading.cross_reference |
* 1:30 P.M.
- 9:30 A.M.
- 11:00 A.M.
- 3:00 P.M.
= Đổi chỗ với phần thảo luận → 1:30.
? What does Mr. Fisher say he will do? | reading.detail |
* Revise a program
- Call the mayor
- Book a larger room
- Contact Mr. Lin
= "update the online program today".

@f3_p7_14 p=7 d=5 t=transportation u=TEST
# notice | Service Update
Metro Bus Route 22 — Detour
From June 2 to June 27, Route 22 will not stop at Central Park Station due to road construction on Lake Avenue. Passengers should use the temporary stop on Elm Street, one block north. Buses will run every 12 minutes instead of every 10 minutes during this period.
# email | To: Metro Customer Service | From: Kevin Wright | Date: June 9 | Subject: Route 22
To whom it may concern,

I take Route 22 to work every day from Central Park. Since the detour began, I have arrived late twice because buses are often full by the time they reach the Elm Street stop.

Would it be possible to add more buses during the morning rush hour, at least until the construction is finished?

Kevin Wright
# email | To: Kevin Wright | From: Metro Customer Service | Date: June 11 | Subject: RE: Route 22
Dear Mr. Wright,

Thank you for your feedback. Starting June 16, we will add two extra buses on Route 22 between 7 and 9 A.M. until construction is complete. We have also enclosed a free one-week pass as an apology for the inconvenience.

Metro Customer Service
? Why will Route 22 change? | reading.reason |
* A road is being worked on.
- A station is being renovated.
- New buses are being tested.
- A park is hosting an event.
= Thi công đường Lake Avenue.
? How often will buses run during the detour? | reading.detail |
* Every 12 minutes
- Every 10 minutes
- Every 15 minutes
- Every 20 minutes
= "every 12 minutes instead of every 10".
? What problem does Mr. Wright describe? | reading.problem |
* Buses are crowded.
- The new stop is hard to find.
- Fares have increased.
- Drivers are rude.
= Xe thường đầy khi tới trạm Elm Street.
? When will the extra buses stop running? | reading.cross_reference |
* After June 27
- On June 16
- On June 9
- At the end of July
= Đến khi thi công xong; thông báo cho biết đến 27/6.
? In the notice, the word "run" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* operate
- hurry
- manage
- extend
= "Buses will run every 12 minutes" → xe buýt chạy (hoạt động) mỗi 12 phút → operate.

@f3_p7_15 p=7 d=5 t=marketing u=TEST
# email | To: Amy Cho | From: Lucas Grant | Date: August 4 | Subject: Brochure printing
Hi Amy,

The final design for our autumn product brochure is attached. We need 2,000 copies by August 20 for the trade show in Chicago. Could you get price quotes from a few printers and choose the best option? Glossy paper would be ideal, but stay within our budget of $1,500.

Thanks,
Lucas
# form | Price Quotes
Printer — 2,000 brochures (glossy) — Delivery time
QuickPrint — $1,350 — 5 business days
Apex Graphics — $1,600 — 3 business days
Riverside Press — $1,200 — 15 business days
ColorWorks — $1,450 — 8 business days
# email | To: Lucas Grant | From: Amy Cho | Date: August 6 | Subject: RE: Brochure printing
Hi Lucas,

I've placed the order with the cheapest printer that can deliver on time. The brochures should arrive several days before the show. I also asked them to send a sample copy first so we can check the colors.

Amy
? Why does Mr. Grant need the brochures? | reading.purpose |
* For an industry event
- For a product launch party
- For a mailing to customers
- For a store opening
= Hội chợ thương mại ở Chicago.
? What does Mr. Grant ask Ms. Cho to do? | reading.request |
* Compare printing companies
- Redesign a brochure
- Travel to Chicago
- Increase a budget
= Lấy báo giá và chọn phương án tốt nhất.
? Which printer is over the budget? | reading.cross_reference |
* Apex Graphics
- QuickPrint
- Riverside Press
- ColorWorks
= $1,600 > $1,500.
? Which printer did Ms. Cho most likely choose? | reading.cross_reference |
* QuickPrint
- Apex Graphics
- Riverside Press
- ColorWorks
= Riverside rẻ nhất nhưng 15 ngày (quá hạn 20/8); QuickPrint rẻ kế tiếp và kịp.
? What did Ms. Cho request from the printer? | reading.detail |
* A sample
- A discount
- Faster delivery
- A different paper
= "send a sample copy first".
