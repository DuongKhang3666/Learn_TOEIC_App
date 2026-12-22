// Full test 4 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f4_p1_01 p=1 d=1 t=office u=TEST img=f4_p1_01.jpg
img: An old computer, a telephone and a book are on a wooden desk. No one is sitting at the desk.
? _ | listening.photo_state | person_absent
* A telephone is on a desk.
- A man is talking on the phone.
- A computer is being repaired.
- A desk is being moved.
= Không có người → loại câu hành động. Điện thoại đặt trên bàn.
~ telephone, desk

@f4_p1_02 p=1 d=1 t=outdoors u=TEST img=f4_p1_02.jpg
img: An empty bench sits beside a path in a park. Trees with autumn leaves line the path.
? _ | listening.photo_state | person_absent
* A bench is next to a walkway.
- Some people are sitting on a bench.
- Some leaves are being raked.
- A path is being paved.
= Ghế trống, không có người. Ghế nằm cạnh lối đi.
~ bench, walkway

@f4_p1_03 p=1 d=2 t=dining u=TEST img=f4_p1_03.jpg
img: A chef in a striped apron is cutting food on a green board in a restaurant kitchen. Steel stoves are behind him.
? _ | listening.photo_action | related_object
* A chef is working in a kitchen.
- A chef is hanging up some ladles.
- A chef is washing some dishes.
- A chef is serving customers.
= Đầu bếp đang thái đồ ăn trong bếp nhà hàng; không treo muôi, không rửa bát, không phục vụ khách.
~ apron, cutting board

@f4_p1_04 p=1 d=2 t=retail u=TEST img=f4_p1_04.jpg
img: A checkout counter in a store has two computer screens and a card reader on it. No cashier is at the counter.
? _ | listening.photo_state | person_absent
* Some screens have been set up on a counter.
- A cashier is counting some money.
- A customer is paying for groceries.
- Some bags are being filled.
= Không có người ở quầy → loại các câu hành động. Màn hình đã được đặt trên quầy.
~ checkout counter, card reader

@f4_p1_05 p=1 d=3 t=transportation u=TEST img=f4_p1_05.jpg
img: Several small rowboats are tied along a wooden dock on a calm lake. Trees cover the hills in the background. There are no people.
? _ | listening.photo_state | person_absent
* Some boats are lined up along a dock.
- Some people are rowing across a lake.
- A dock is being repaired.
- Some boats are being pulled out of the water.
= Không có người. Thuyền xếp hàng dọc theo bến (trạng thái).
~ dock, rowboat

@f4_p1_06 p=1 d=3 t=office u=TEST img=f4_p1_06.jpg
img: Young people are sitting side by side at a long table, each working on a laptop. Leather sofas are behind them.
? _ | listening.photo_action | related_object
* They're using laptops at a table.
- They're relaxing on some sofas.
- They're closing their laptops.
- They're facing a presenter.
= Mọi người ngồi cạnh nhau dùng laptop. Ghế sofa có trong ảnh nhưng họ không nằm nghỉ trên đó.
~ side by side, laptop

// Part 2 — 25 question-response items
@f4_p2_01 p=2 d=1 t=office u=TEST
> W US: Where is the nearest post office?
? _ | listening.wh_question | wrong_wh
* Two blocks down on Pine Street.
- Before five o'clock.
- I'll send it tomorrow.
= Hỏi Where → địa điểm.

@f4_p2_02 p=2 d=1 t=hr u=TEST
> M CA: Who interviewed the new accountant?
? _ | listening.wh_question | wrong_wh
* Mr. Douglas did.
- On Tuesday afternoon.
- She has a lot of experience.
= Hỏi Who → người.

@f4_p2_03 p=2 d=1 t=events u=TEST
> W UK: What time does the concert begin?
? _ | listening.wh_question | wrong_wh
* At eight in the evening.
- At the city hall.
- Twenty dollars a ticket.
= Hỏi What time → giờ.

@f4_p2_04 p=2 d=1 t=office u=TEST
> M AU: Is this green umbrella by the door yours?
? _ | listening.yes_no |
* No, mine is the black one.
- It's raining heavily.
- Yes, I'll bring it.
= Trả lời Yes/No + giải thích.

@f4_p2_05 p=2 d=2 t=travel u=TEST
> W CA: How many nights will you be staying?
? _ | listening.wh_question | wrong_wh
* Just two.
- In a double room.
- By credit card.
= Hỏi How many → số lượng.

@f4_p2_06 p=2 d=2 t=finance u=TEST
> M UK: Why is the bank closed today?
? _ | listening.wh_question | wrong_wh
* It's a public holiday.
- Across from the library.
- I deposited a check.
= Hỏi Why → lý do.

@f4_p2_07 p=2 d=2 t=dining u=TEST
> W AU: Would you prefer tea or coffee?
? _ | listening.choice |
* Coffee, please.
- Yes, a little sugar.
- I bought it yesterday.
= Câu hỏi lựa chọn → chọn một.

@f4_p2_08 p=2 d=2 t=office u=TEST
> M CA: Can you show me how to use the scanner?
? _ | listening.request |
* Sure, it's quite simple.
- It was scanned this morning.
- I showed up late.
= Lời nhờ → đồng ý.

@f4_p2_09 p=2 d=2 t=marketing u=TEST
> W US: When is the product launch?
? _ | listening.wh_question | wrong_wh
* It's been moved to May.
- At the convention center.
- The new smartphone.
= Hỏi When → thời gian (đã dời sang tháng Năm).

@f4_p2_10 p=2 d=2 t=retail u=TEST
> M AU: Do you carry these hiking boots in a size eleven?
? _ | listening.yes_no |
* Let me check in the back.
- They're good for walking.
- Yes, I hiked there last year.
= Trả lời gián tiếp: để kiểm tra kho.

@f4_p2_11 p=2 d=2 t=transportation u=TEST
> W UK: The train to Boston is running late.
? _ | listening.statement |
* How long is the delay?
- I'm training a new employee.
- It arrived on time.
= Phản hồi bằng câu hỏi tiếp nối. "training" là bẫy âm.

@f4_p2_12 p=2 d=3 t=office u=TEST
> M UK: Haven't you sent the contract to the client yet?
? _ | listening.negative_question |
* I'm still waiting for the legal team.
- A two-year contract.
- She's a regular client.
= Trả lời gián tiếp: chưa gửi vì chờ bộ phận pháp lý.

@f4_p2_13 p=2 d=3 t=hr u=TEST
> W CA: How often do we have performance reviews?
? _ | listening.wh_question | wrong_wh
* Twice a year.
- Very well, thank you.
- In the manager's office.
= Hỏi How often → tần suất.

@f4_p2_14 p=2 d=3 t=events u=TEST
> M CA: Let's ask the hotel for a discount on the rooms.
? _ | listening.suggestion |
* That's worth a try.
- A double room, please.
- They counted the guests.
= Đồng ý với đề xuất.

@f4_p2_15 p=2 d=3 t=technology u=TEST
> W AU: Which computer has the presentation files?
? _ | listening.wh_question | wrong_wh
* The one by the window.
- About fifteen slides.
- It was very informative.
= Hỏi Which → chỉ định cái nào.

@f4_p2_16 p=2 d=3 t=office u=TEST
> M AU: You've already met the new finance director, haven't you?
? _ | listening.tag_question |
* Not yet, but I'm looking forward to it.
- A new direction for the company.
- She'll meet you at noon.
= Trả lời đúng ý: chưa gặp.

@f4_p2_17 p=2 d=3 t=finance u=TEST
> W US: Should we pay the supplier now or at the end of the month?
? _ | listening.choice |
* The contract says thirty days.
- A reliable supplier.
- Yes, we should.
= Trả lời gián tiếp: hợp đồng ghi 30 ngày → cuối tháng.

@f4_p2_18 p=2 d=3 t=manufacturing u=TEST
> M UK: What's causing the noise in the warehouse?
? _ | listening.wh_question | wrong_wh
* They're installing new shelves.
- It's very large.
- No, I didn't notice.
= Hỏi What → nguyên nhân.

@f4_p2_19 p=2 d=3 t=office u=TEST
> W UK: Would you mind closing the blinds in the meeting room?
? _ | listening.request |
* Not at all.
- The meeting went well.
- Yes, it's closed on Sundays.
= "Would you mind…?" → "Not at all" = sẵn lòng.

@f4_p2_20 p=2 d=4 t=retail u=TEST
> M CA: Why hasn't the new shipment been unpacked?
? _ | listening.wh_question | indirect
* Half the staff is out sick.
- It was shipped by air.
- They packed a lunch.
= Lý do gián tiếp: thiếu người.

@f4_p2_21 p=2 d=4 t=marketing u=TEST
> W CA: I think the ad should be shorter.
? _ | listening.statement |
* I agree, thirty seconds is too long.
- It was added last week.
- A short trip to the coast.
= Đồng ý ý kiến.

@f4_p2_22 p=2 d=4 t=travel u=TEST
> M AU: Where can I pick up my rental car?
? _ | listening.wh_question | wrong_wh
* At the counter on level two.
- For three days.
- A compact model.
= Hỏi Where → nơi nhận xe.

@f4_p2_23 p=2 d=4 t=office u=TEST
> W US: Isn't the budget meeting this afternoon?
? _ | listening.negative_question | indirect
* It was postponed until Monday.
- About two hours.
- The budget was approved.
= Đính chính lịch.

@f4_p2_24 p=2 d=4 t=hr u=TEST
> M UK: Who's going to replace Martin while he's on leave?
? _ | listening.wh_question | indirect
* We're still discussing that.
- He's going to Spain.
- Please leave it on my desk.
= Trả lời gián tiếp: chưa quyết.

@f4_p2_25 p=2 d=4 t=events u=TEST
> W AU: The speaker's flight has been canceled.
? _ | listening.statement |
* Can she join us by video?
- The flight attendant was kind.
- I'll speak to you later.
= Phản hồi bằng giải pháp.

// Part 3 — 13 conversations
@f4_p3_01 p=3 d=3 t=office u=TEST
> W US: Jason, do you have a minute? I'm trying to book a meeting room for tomorrow morning, but the online system won't let me log in.
> M UK: Oh, they changed the system last week. You need to reset your password first.
> W US: I didn't know that. How do I do it?
> M UK: Click the link at the bottom of the login page. You'll get an e-mail with instructions.
? What is the woman trying to do? | listening.main_idea | word_repeat
* Book a space for a meeting
- Reset her e-mail password
- Install a new online system
- Reschedule a meeting to tomorrow
= Đặt phòng họp cho sáng mai. B, C lặp "password", "system" — đó là cách giải quyết/nguyên nhân.
? Why is the woman unable to log in? | listening.reason | time_shift
* A system was recently updated.
- Her account was closed last week.
- The meeting rooms are fully booked.
- She typed the wrong e-mail address.
= "they changed the system last week. You need to reset your password first."
? What does the man tell the woman to do? | listening.suggestion | word_repeat
* Follow a link on a Web page
- Wait for an e-mail from a manager
- Book the room by phone
- Log in from a different page
= "Click the link at the bottom of the login page." B lặp "e-mail" nhưng e-mail sẽ tới sau khi nhấn link.

@f4_p3_02 p=3 d=2 t=retail u=TEST
> M CA: Hi, I'm looking for a gift for my sister. She loves gardening.
> W AU: We just got these gardening tool sets. They come in a nice wooden box.
> M CA: They look great. How much are they?
> W AU: They're forty-five dollars. And if you buy one today, we'll wrap it for free.
> M CA: Perfect. I'll take one.
? Who is the man shopping for? | listening.detail |
* A family member
- A coworker
- A client
- A neighbor
= Mua quà cho em/chị gái.
? What does the woman say about the tool sets? | listening.detail |
* They arrived recently.
- They are on sale.
- They are handmade.
- They are almost sold out.
= "We just got these".
? What will the store do for free? | listening.offer |
* Wrap a gift
- Deliver an item
- Engrave a name
- Extend a warranty
= Gói quà miễn phí.

@f4_p3_03r p=3 d=2 t=transportation u=TEST
> W US: Excuse me, are you two also waiting for the shuttle to the airport?
> M1 UK: Yes, but it was supposed to come at two fifteen, and it's almost two thirty.
> M2 AU: I just called the shuttle company. The driver is stuck in traffic on the bridge.
> W US: Oh no. My flight leaves at four. Do you think we should share a taxi instead?
> M1 UK: That's a good idea. The taxi stand is just around the corner.
? What are the speakers waiting for? | listening.detail |
* An airport shuttle
- A train
- A tour bus
- A ferry
= "waiting for the shuttle to the airport".
? According to one of the men, what caused the delay? | listening.reason |
* Heavy traffic
- Bad weather
- A mechanical problem
- A scheduling error
= "The driver is stuck in traffic on the bridge".
? What will the speakers probably do next? | listening.next_action |
* Take a taxi together
- Call the airport
- Wait for the next shuttle
- Walk to the bridge
= Đề nghị đi chung taxi và đồng ý → "The taxi stand is just around the corner".
~ shuttle, stuck in traffic, taxi stand

@f4_p3_04 p=3 d=4 t=hr u=TEST
> M UK: Hi, Angela. I wanted to talk to you about the leadership training program. Are you still interested?
> W CA: Definitely. But I heard it's three full days. I'm worried about my project deadline.
> M UK: The next session isn't until October, so you'd have time to finish the project first.
> W CA: In that case, I'd love to join. Should I fill out an application?
> M UK: Yes, it's on the intranet. Submit it by the end of the month.
? What are the speakers discussing? | listening.main_idea | word_repeat
* A professional development opportunity
- A deadline for a client project
- An application for a new position
- A schedule change for October
= Chương trình đào tạo lãnh đạo. B, C lặp "project deadline", "application".
? Why does the woman hesitate at first? | listening.problem |
* She is concerned about her workload.
- She does not want to travel.
- She thinks the program is too expensive.
- She has already attended the program.
= Lo khoá kéo dài ba ngày ảnh hưởng hạn chót dự án.
? What does the man ask the woman to do by the end of the month? | listening.request | time_shift
* Submit a form
- Finish her project
- Attend the first session
- Talk to her supervisor
= "Submit it (the application) by the end of the month." B: dự án có thể làm xong trước tháng Mười.

@f4_p3_05 p=3 d=3 t=dining u=TEST
> W AU: Thanks for calling Sunrise Catering. How can I help?
> M US: Hi, I'm organizing a lunch for our office next Thursday. About thirty people. Do you deliver to the Fairfield business park?
> W AU: Yes, we do. Delivery is free for orders over three hundred dollars.
> M US: Great. Some of our staff are vegetarian. Do you have options for them?
> W AU: Of course. I'll e-mail you our menu with the vegetarian dishes marked.
? Why is the man calling? | listening.purpose |
* To arrange food for an event
- To complain about a delivery
- To book a restaurant table
- To apply for a job
= Đặt đồ ăn cho bữa trưa công ty.
? What does the woman say about delivery? | listening.detail |
* It can be free.
- It takes two days.
- It is only available on weekends.
- It is handled by another company.
= Miễn phí cho đơn trên 300 đô.
? What will the woman send? | listening.next_action |
* A menu
- A contract
- An invoice
- A coupon
= E-mail thực đơn.

@f4_p3_06 p=3 d=3 t=technology u=TEST
> M CA: Lauren, the new accounting software is supposed to be installed this weekend, right?
> W US: Yes, the IT team will do it Saturday. But we need to back up all our files before Friday evening.
> M CA: All of them? That will take hours.
> W US: Only the files from this year. I'll send everyone a list of the folders to copy.
? What will happen this weekend? | listening.detail |
* Software will be installed.
- The office will be painted.
- A training will be held.
- New computers will arrive.
= Cài phần mềm kế toán.
? What does the man imply when he says, "That will take hours"? | listening.implied_meaning |
* He thinks a task is too big.
- He wants to work overtime.
- He needs a faster computer.
- He has finished already.
= Ngụ ý việc sao lưu quá lớn.
? What will the woman send? | listening.next_action |
* A list of folders
- A training video
- A software manual
- A new password
= Danh sách thư mục cần sao chép.

@f4_p3_07 p=3 d=4 t=construction u=TEST
> W UK: Mr. Hassan, this is Joanne from Brightway Builders. We're scheduled to start your kitchen renovation on Monday.
> M AU: Yes, I'm looking forward to it.
> W UK: Unfortunately, the cabinets you ordered won't arrive until Wednesday. We can still start removing the old ones on Monday, though.
> M AU: That's fine. Will this delay the finish date?
> W UK: Maybe by a day or two. I'll call you on Wednesday with an update.
? Why is the woman calling? | listening.purpose | word_repeat
* To inform the man about a late shipment
- To cancel a renovation project
- To ask the man to choose new cabinets
- To change the start date to Wednesday
= Tủ bếp giao trễ tới thứ Tư. D lặp "Wednesday" nhưng công việc vẫn bắt đầu thứ Hai.
? What will the workers do on Monday? | listening.detail | word_repeat
* Take out the existing cabinets
- Install the new cabinets
- Deliver some materials
- Measure the kitchen
= "start removing the old ones on Monday". B sai vì tủ mới thứ Tư mới tới.
? What does the woman say about the finish date? | listening.detail |
* It might be slightly later than planned.
- It will be moved to Wednesday.
- It cannot be decided until Monday.
- It will not change.
= "Maybe by a day or two."

@f4_p3_08r p=3 d=4 t=travel u=TEST
> W1 CA: Okay, let's finalize the plan for the sales trip to Singapore. Mei, did you book the flights?
> W2 US: Yes, we leave on the ninth and return on the fourteenth. But the hotel near the convention center was full.
> M UK: I found another one about ten minutes away by train. It has meeting rooms we can rent.
> W1 CA: That's actually better. We could meet our distributors there instead of at a restaurant.
> M UK: I'll reserve a meeting room for the eleventh, then.
> W2 US: And I'll update the trip schedule and share it with everyone.
? What is the purpose of the trip? | listening.purpose |
* To do sales work
- To attend a training course
- To open a new office
- To take a vacation
= "the plan for the sales trip to Singapore".
? What does the man say about the hotel he found? | listening.detail |
* It has rooms for meetings.
- It is next to the convention center.
- It includes free breakfast.
- It was recently renovated.
= "It has meeting rooms we can rent".
? What will the man do? | listening.next_action |
* Reserve a room for a meeting
- Book a restaurant table
- Contact some distributors
- Share a schedule
= "I'll reserve a meeting room for the eleventh".
~ distributor, convention center, finalize

@f4_p3_09 p=3 d=4 t=marketing u=TEST
> W AU: Hi, Ben. Did you see the sales figures for our new energy drink?
> M UK: I did. They're lower than we expected, especially among younger customers.
> W AU: I think the problem is the advertising. The TV ads don't reach that age group.
> M UK: Good point. Let's try promoting it on social media and through sponsored sports events.
> W AU: I'll put together a proposal for the marketing director.
? What problem are the speakers discussing? | listening.problem |
* Low sales of a product
- High production costs
- A delayed product launch
- Negative customer reviews
= Doanh số thấp hơn dự kiến.
? What does the woman say about the TV ads? | listening.detail |
* They do not reach young people.
- They are too expensive.
- They contain errors.
- They are too long.
= "don't reach that age group".
? What will the woman prepare? | listening.next_action |
* A proposal
- A budget report
- A product sample
- A customer survey
= Đề xuất gửi giám đốc marketing.

@f4_p3_10 p=3 d=4 t=office u=TEST
> M CA: Hi, Nina, hi, Carl. Thanks for meeting. The client wants the website redesign finished two weeks earlier than planned.
> W UK: Two weeks? We're already working on three other projects.
> M AU: Maybe we could hire a freelance designer for the graphics.
> M CA: That's a good idea, Carl. Can you contact the agency we used last year?
> M AU: Sure, I'll call them after lunch.
? What problem does the man mention? | listening.problem |
* A client wants a project completed sooner.
- A client has rejected a design.
- The team has lost a designer.
- Another project is over budget.
= Khách muốn xong sớm hai tuần.
? Why does the woman say, "We're already working on three other projects"? | listening.implied_meaning | implied_meaning
* To express concern about the team's capacity
- To suggest the client choose another agency
- To explain why a project was late last year
- To ask for permission to hire more staff
= Ý: nhóm đã quá tải, khó rút ngắn hai tuần. D sai: người đề xuất thuê là Carl.
? What will Carl do after lunch? | listening.next_action | wrong_speaker
* Get in touch with a company they worked with before
- Meet with the client to discuss the schedule
- Design the website graphics himself
- Hire a full-time employee
= "Can you contact the agency we used last year?" — "I'll call them after lunch".

@f4_p3_11 p=3 d=4 t=retail u=TEST
g: Store Directory
g| Floor | Department
g| 1 | Cosmetics
g| 2 | Women's Clothing
g| 3 | Home Goods
g| 4 | Electronics
> W US: Excuse me, I'm looking for a coffee maker. Is it on this floor?
> M CA: No, this floor is clothing. Kitchen appliances are with home goods.
> W US: Thanks. Do you know if there are any sales on appliances right now?
> M CA: Yes, everything in that department is thirty percent off this weekend. Just take the escalator behind you.
? What is the woman looking for? | listening.detail |
* A kitchen appliance
- A piece of clothing
- A cosmetic product
- A television
= Máy pha cà phê.
? Look at the graphic. Which floor will the woman most likely go to? | listening.graphic | d=4
* Floor 3
- Floor 1
- Floor 2
- Floor 4
= Đồ gia dụng ở tầng 3.
? What does the man say about this weekend? | listening.detail |
* There is a sale.
- The store will close early.
- A new department will open.
- The escalator will be repaired.
= Giảm 30%.

@f4_p3_12r p=3 d=4 t=finance u=TEST
g: Business Account Plans
g| Plan | Monthly fee | Free transfers | Online banking
g| Basic | $0 | 10 | Yes
g| Standard | $15 | 50 | Yes
g| Plus | $30 | Unlimited | Yes
g| Premium | $60 | Unlimited | Yes + advisor
> M CA: Hello, I run a small catering company, and I'd like to open a business account.
> W AU: Of course. How many payments do you usually make each month?
> M CA: Around forty. We pay a lot of food suppliers. I'd like to keep the monthly fee as low as possible, though.
> W AU: Then this plan should be right for you. I'll just need a copy of your business registration certificate.
? What kind of business does the man own? | listening.detail |
* A catering company
- A grocery store
- A cleaning service
- A travel agency
= "I run a small catering company".
? Look at the graphic. Which plan will the man most likely choose? | listening.graphic | d=4
* Standard
- Basic
- Plus
- Premium
= Khoảng 40 lần chuyển/tháng, phí thấp nhất có thể → Standard (50 lần miễn phí, $15).
? What does the woman ask the man to provide? | listening.request |
* A registration document
- A list of suppliers
- A recent bank statement
- A signed contract
= "a copy of your business registration certificate".
~ business account, monthly fee, certificate

@f4_p3_13r p=3 d=5 t=events u=TEST
g: Seminar Schedule — Saturday
g| Time | Session | Room
g| 9:00 | Digital Marketing Basics | 101
g| 10:30 | Negotiation Skills | 204
g| 1:00 | Managing Remote Teams | 102
g| 2:30 | Personal Finance | 305
> W CA: Hi, Tom. Are you going to any sessions at the seminar on Saturday?
> M US: Yes, the one right after lunch. My department has just started working from home two days a week, so I think it'll be useful.
> W CA: I'll join you. Oh, but I heard the speaker for that session changed. It's now the author of the book we read last year.
> M US: Really? Then I'll bring my copy. Maybe she'll sign it.
? Why is the man interested in a session? | listening.reason |
* His team has started working remotely.
- He is learning about marketing.
- He wants to improve his negotiating.
- He is planning his retirement.
= "My department has just started working from home two days a week".
? Look at the graphic. Which room will the speakers go to? | listening.graphic | d=5
* 102
- 101
- 204
- 305
= Buổi ngay sau giờ trưa là "Managing Remote Teams" lúc 1:00 → phòng 102.
? What does the man say he will bring? | listening.detail |
* A book
- A laptop
- A business card
- A registration form
= "Then I'll bring my copy" (cuốn sách của tác giả).
~ seminar, session, remote

// Part 4 — 10 talks
@f4_p4_01 p=4 d=2 t=transportation u=TEST
> M CA: Attention, all passengers on Flight 286 to Vancouver. Due to a mechanical issue, this flight will now depart from Gate 31 instead of Gate 18. The new departure time is 5:45 P.M. Passengers who need assistance getting to the new gate should speak to an airline employee at the service desk. We apologize for the inconvenience.
? What is the purpose of the announcement? | listening.purpose |
* To announce a gate change
- To call passengers for boarding
- To report lost luggage
- To advertise a lounge
= Đổi cổng khởi hành.
? What caused the change? | listening.reason |
* A mechanical problem
- Bad weather
- A crew shortage
- Heavy traffic
= "Due to a mechanical issue".
? What should passengers who need help do? | listening.request |
* Go to a service desk
- Call a phone number
- Wait at Gate 18
- Use a mobile app
= Gặp nhân viên tại quầy dịch vụ.

@f4_p4_02 p=4 d=3 t=retail u=TEST
> W UK: Hello, this message is for Mr. Silva. This is Danielle from Parker Furniture. The sofa you ordered has arrived at our warehouse. We can deliver it this Thursday or Friday between nine and noon. Please call us back at 555-0177 to let us know which day works best for you. Thank you for shopping with Parker Furniture.
? Why is the speaker calling? | listening.purpose | word_repeat
* To schedule the delivery of a purchase
- To say an item is out of stock
- To ask Mr. Silva to visit the warehouse
- To confirm a payment
= Sofa đã về kho, sắp xếp ngày giao. C lặp "warehouse".
? What is said about the delivery? | listening.detail |
* It would take place before noon.
- It would cost extra on Friday.
- It requires a signature online.
- It is planned for next week.
= "between nine and noon".
? What is Mr. Silva asked to do? | listening.request |
* Let the store know his preferred day
- Choose a different sofa
- Pick up the sofa on Thursday
- Visit the store's Web site
= Gọi lại để báo ngày phù hợp.

@f4_p4_03r p=4 d=3 t=media u=TEST
> M US: You're listening to Morning Business on Radio 88. Our top story: Fenwick Motors announced yesterday that it will build a new factory outside Dayton. The plant is expected to employ about eight hundred people when it opens in two years. Local officials welcomed the news. The mayor said, and I quote, "This is the best thing to happen to our city in a decade." Construction is set to begin in the spring. After the break, we'll talk to a Fenwick spokesperson about the hiring plan.
? What is the news report mainly about? | listening.main_idea |
* A new factory
- An election
- A car sale
- A construction delay
= "will build a new factory outside Dayton".
? Why does the speaker quote the mayor? | listening.implied_meaning | d=4
* To show that local leaders are pleased
- To criticize a decision
- To introduce a new mayor
- To explain a construction schedule
= Trích lời thị trưởng "điều tốt nhất trong mười năm" → lãnh đạo địa phương rất vui với tin này.
? What will the listeners hear after the break? | listening.next_action |
* An interview with a company representative
- A weather report
- A traffic update
- An advertisement for cars
= "we'll talk to a Fenwick spokesperson about the hiring plan".
~ plant, spokesperson, employ

@f4_p4_04 p=4 d=3 t=office u=TEST
> W CA: Hi everyone, I'd like to begin today's staff meeting with an announcement. Our company has been named one of the top ten places to work in the region by Business Monthly magazine. This is because of your hard work and positive attitude. To thank you, management has decided to give everyone an extra day off this year. Details will be in an e-mail from human resources.
? What is the main topic of the announcement? | listening.main_idea |
* An award the company received
- A new manager
- A change in working hours
- A magazine subscription
= Được bình chọn top 10 nơi làm việc.
? What will employees receive? | listening.detail |
* An additional holiday
- A cash bonus
- A free magazine
- A team dinner
= Thêm một ngày nghỉ.
? How will employees get more information? | listening.detail |
* By e-mail
- At the next meeting
- From their managers
- On a notice board
= E-mail từ phòng nhân sự.

@f4_p4_05 p=4 d=4 t=events u=TEST
> M UK: Welcome to the Greenfield Art Gallery. Today's tour will last about one hour. We'll start with our collection of modern sculptures on the first floor, and then move upstairs to the new photography exhibition, which opened just last week. Please note that photos are not allowed in the photography room. At the end of the tour, you'll receive a coupon for ten percent off in our gift shop.
? Who most likely is the speaker? | listening.speaker_identity | word_repeat
* A tour guide
- A photographer
- A gift shop clerk
- A sculptor
= Dẫn tour trong phòng tranh. B, C, D lặp "photography", "gift shop", "sculptures".
? What does the speaker say about the photography exhibition? | listening.detail | word_repeat
* It has just opened.
- It is on the first floor.
- Visitors may take pictures there.
- It will close next week.
= "opened just last week". C ngược lại: không được chụp ảnh.
? What will the listeners receive at the end of the tour? | listening.detail |
* A reduced price on items in a shop
- A free photograph
- A guide to the sculptures
- A ticket for another exhibition
= Phiếu giảm 10% ở cửa hàng quà tặng.

@f4_p4_06 p=4 d=3 t=hr u=TEST
> W AU: Hi, Tom, it's Elaine from human resources. I'm calling about the job posting for the warehouse supervisor position. You asked me to post it on our website, but I noticed that the salary range isn't included. Many applicants want to see that information before applying. Could you send me the salary range by tomorrow so I can update the posting? Thanks.
? What is the message about? | listening.main_idea |
* A job advertisement
- A new employee
- A warehouse problem
- A salary increase
= Tin tuyển dụng.
? What problem does the speaker mention? | listening.problem |
* Some information is missing.
- The website is down.
- A position has been filled.
- The deadline has passed.
= Thiếu mức lương.
? What does the speaker ask Tom to do? | listening.request |
* Provide some figures
- Interview applicants
- Call a candidate
- Revise a contract
= Gửi mức lương.

@f4_p4_07r p=4 d=4 t=manufacturing u=TEST
> W CA: Good morning. Before the first shift begins, I want to talk about the new labeling machine on Line Two. It can label twice as many bottles per hour as the old one. Some of you have asked if that means we'll need fewer people on the line. Absolutely not. With the extra speed, we're taking on two new clients next month. Over the next three days, the manufacturer's trainer will show each team how to operate the machine. Please check the schedule on the notice board.
? What is the topic of the talk? | listening.main_idea |
* A new machine
- A safety inspection
- A change in shifts
- A product recall
= "the new labeling machine on Line Two".
? Why does the speaker say, "Absolutely not"? | listening.implied_meaning | d=5
* To reassure workers about their jobs
- To refuse a request for new equipment
- To reject a client's order
- To deny that the machine is faster
= Trả lời lo lắng "có cần ít người hơn không" → khẳng định không ai mất việc.
? What should the listeners check? | listening.request |
* A training schedule
- A list of clients
- A machine manual
- A delivery date
= "the manufacturer's trainer will show each team... Please check the schedule on the notice board".
~ labeling machine, shift, notice board

@f4_p4_08 p=4 d=4 t=finance u=TEST
> W US: Thank you all for attending this workshop on personal finance. Today, we'll focus on creating a monthly budget. Many people think budgeting means cutting out everything fun, but that's not true. It's really about knowing where your money goes. In a moment, I'll hand out a worksheet. Please write down everything you spent money on last week, even small things like coffee.
? Who most likely are the listeners? | listening.listener |
* Participants in a class
- Bank employees
- Coffee shop owners
- Financial advisers
= "Thank you all for attending this workshop".
? What does the speaker imply about budgeting? | listening.implied_meaning | inference
* It does not have to stop people from enjoying themselves.
- It is mainly useful for large purchases.
- It requires the help of an expert.
- It takes several months to learn.
= "Many people think budgeting means cutting out everything fun, but that's not true."
? What will the listeners do next? | listening.next_action | time_shift
* List their recent expenses
- Plan next week's purchases
- Buy coffee during a break
- Open a savings account
= Ghi mọi khoản đã chi "last week". B đổi thời gian thành tuần tới.

@f4_p4_09r p=4 d=4 t=technology u=TEST
g: Software Update Schedule
g| Department | Update date
g| Sales | March 3
g| Accounting | March 5
g| Human Resources | March 8
g| Customer Service | March 10
> M AU: Hi, this is Ethan from IT. I'm calling to let your department know about the security update next week. Normally, your team would be updated first, on the third. However, many of you are at the sales conference that week, so we've switched dates with Customer Service. On your update day, please leave your computers turned on when you go home. The update runs overnight, and it should be ready when you arrive in the morning.
? What is the purpose of the call? | listening.purpose |
* To give information about a software update
- To report a security problem
- To invite listeners to a conference
- To schedule a computer repair
= "to let your department know about the security update next week".
? Look at the graphic. When will the listener's department be updated? | listening.graphic | d=4
* March 10
- March 3
- March 5
- March 8
= Phòng của người nghe vốn được cập nhật ngày 3 (Sales), đã đổi ngày với Customer Service → March 10.
? What are the listeners asked to do? | listening.request |
* Leave their computers on
- Change their passwords
- Attend a training session
- Back up their files
= "please leave your computers turned on when you go home".
~ security update, switch, overnight

@f4_p4_10 p=4 d=4 t=events u=TEST
g: Conference Rooms
g| Room | Session
g| Room 101 | Sales Strategies
g| Room 102 | Digital Marketing
g| Room 201 | Leadership
g| Room 202 | Customer Service
> W UK: Good afternoon, everyone, and thank you for coming to the Regional Business Conference. A quick update about the afternoon sessions. The projector in Room 102 isn't working, so the digital marketing session will move to Room 202, and the customer service session will move to Room 102, since it doesn't need a projector. Coffee will be served in the lobby at three o'clock.
? What problem does the speaker mention? | listening.problem |
* A projector is broken.
- A speaker is absent.
- A room is too small.
- The coffee is late.
= Máy chiếu phòng 102 hỏng.
? Look at the graphic. Which session will be held in Room 102? | listening.graphic | d=4
* Customer Service
- Sales Strategies
- Digital Marketing
- Leadership
= Phiên Customer Service chuyển sang 102.
? What will happen at three o'clock? | listening.detail |
* Refreshments will be served.
- The conference will end.
- A keynote speech will begin.
- Prizes will be awarded.
= Phục vụ cà phê.
