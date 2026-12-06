// Full test 3 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f3_p1_01 p=1 d=1 t=office u=TEST img=f3_p1_01.jpg
img: Several people are working on laptops at long desks in a large office. Ceiling fans and lights hang above them.
? _ | listening.photo_action |
* Some people are working at desks.
- Some people are installing a ceiling fan.
- Some people are closing the curtains.
- Some people are moving desks out of a room.
= Mọi người đang làm việc với laptop tại bàn. Quạt trần và rèm có trong ảnh nhưng không ai lắp quạt hay kéo rèm.
~ ceiling fan, desk

@f3_p1_02 p=1 d=1 t=dining u=TEST img=f3_p1_02.jpg
img: Tables and chairs are arranged in an empty dining room. Lamps hang from the ceiling, and large windows line the walls.
? _ | listening.photo_state | person_absent
* Some lamps are hanging above the tables.
- Some diners are ordering food.
- A server is clearing a table.
- Some windows are being washed.
= Phòng ăn không có người → loại câu có hành động. Đèn treo phía trên bàn (trạng thái).
~ dining room, hang

@f3_p1_03 p=1 d=2 t=transportation u=TEST img=f3_p1_03.jpg
img: Travelers with suitcases are walking through a bright airport terminal. Self-service check-in machines stand in a row.
? _ | listening.photo_state |
* Some machines have been placed in a row.
- Some travelers are boarding an airplane.
- Some suitcases are being weighed.
- A terminal is being cleaned.
= Các máy check-in tự động đã được đặt thành hàng. Người đi đường có vali nhưng không lên máy bay hay cân hành lý.
~ terminal, check-in

@f3_p1_04 p=1 d=2 t=construction u=TEST img=f3_p1_04.jpg
img: Workers in hard hats and safety vests are looking at plans spread out on a table at a building site. Wooden frames stand behind them.
? _ | listening.photo_action | related_object
* Some workers are reviewing some plans.
- Some workers are carrying wooden boards.
- Some workers are taking off their helmets.
- Some workers are painting a wall.
= Công nhân đang xem bản vẽ trên bàn. Khung gỗ có trong ảnh nhưng không ai mang ván; họ vẫn đội mũ bảo hộ.
~ hard hat, plan

@f3_p1_05 p=1 d=3 t=retail u=TEST img=f3_p1_05.jpg
img: A woman in a hat is holding some bananas at a market stall. Large piles of bananas are in front of her, and a boy is standing beside her.
? _ | listening.photo_action | related_object
* Some fruit is piled up at a stall.
- A woman is peeling a banana.
- A boy is paying a cashier.
- Some fruit is being loaded into a truck.
= Chuối chất đống ở quầy hàng (trạng thái). Cô ấy cầm chuối nhưng không bóc vỏ; không có thu ngân hay xe tải.
~ stall, pile up

@f3_p1_06 p=1 d=3 t=facilities u=TEST img=f3_p1_06.jpg
img: A long hallway with a shiny floor. Some chairs have been placed against the wall, and pictures hang along the hallway. No one is there.
? _ | listening.photo_state | person_absent
* Some chairs have been placed against a wall.
- A floor is being polished.
- Some pictures are being hung.
- People are waiting in a hallway.
= Không có người → loại các câu bị động tiếp diễn (đang được lau/treo). Ghế đã được đặt sát tường (trạng thái).
~ hallway, against the wall

// Part 2 — 25 question-response items
@f3_p2_01 p=2 d=1 t=office u=TEST
> M UK: Where did you put the printer paper?
? _ | listening.wh_question | wrong_wh
* In the cabinet by the door.
- About twenty pages.
- Yes, it's printing now.
= Hỏi Where → cần nơi chốn.

@f3_p2_02 p=2 d=1 t=events u=TEST
> W US: Who's giving the opening speech tomorrow?
? _ | listening.wh_question | wrong_wh
* The company president.
- At nine o'clock sharp.
- It was very inspiring.
= Hỏi Who → cần người.

@f3_p2_03 p=2 d=1 t=travel u=TEST
> M CA: How long will the renovation take?
? _ | listening.wh_question | wrong_wh
* Around three weeks.
- The lobby and the kitchen.
- It looks much brighter.
= Hỏi How long → khoảng thời gian.

@f3_p2_04 p=2 d=2 t=hr u=TEST
> W AU: Why was the interview rescheduled?
? _ | listening.wh_question | wrong_wh
* The candidate's flight was canceled.
- In the second conference room.
- Yes, she was hired last week.
= Hỏi Why → cần lý do.

@f3_p2_05 p=2 d=1 t=dining u=TEST
> M AU: When does the cafeteria open?
? _ | listening.wh_question | wrong_wh
* At seven thirty every morning.
- On the ground floor.
- The soup is excellent.
= Hỏi When → thời gian.

@f3_p2_06 p=2 d=2 t=retail u=TEST
> W UK: Do you sell batteries for this camera?
? _ | listening.yes_no | similar_sound
* They're in aisle four.
- Yes, I took a lot of pictures.
- The cell phone is on sale.
= Câu trả lời gián tiếp: chỉ chỗ để pin → nghĩa là có bán.

@f3_p2_07 p=2 d=2 t=office u=TEST
> M UK: Would you like me to send the report now or after lunch?
? _ | listening.choice |
* Now would be better.
- I had a sandwich.
- Yes, I'd like that.
= Câu hỏi lựa chọn → chọn một phương án, không trả lời Yes.

@f3_p2_08 p=2 d=2 t=finance u=TEST
> W CA: Haven't the invoices been paid yet?
? _ | listening.negative_question |
* I'll check with accounting.
- A price of fifty dollars.
- I haven't seen that movie.
= Không chắc → đề nghị kiểm tra với phòng kế toán.

@f3_p2_09 p=2 d=2 t=office u=TEST
> M CA: The copy machine is jammed again.
? _ | listening.statement |
* I'll call the repair service.
- Twenty copies, please.
- Strawberry jam is my favorite.
= Câu trần thuật nêu vấn đề → phản hồi bằng giải pháp. "jam" là bẫy âm.

@f3_p2_10 p=2 d=2 t=marketing u=TEST
> W US: Which design did the client choose?
? _ | listening.wh_question | wrong_wh
* The one with the blue logo.
- By next Thursday.
- She signed the contract.
= Hỏi Which → chọn một cái cụ thể.

@f3_p2_11 p=2 d=2 t=office u=TEST
> M AU: Could you help me move these boxes?
? _ | listening.request |
* Sure, where do they go?
- They arrived this morning.
- I moved here last year.
= Lời nhờ vả → đồng ý và hỏi thêm.

@f3_p2_12 p=2 d=3 t=hr u=TEST
> W AU: You're attending the training session, aren't you?
? _ | listening.tag_question |
* I have to meet a client then.
- The train leaves at noon.
- It's a new session.
= Trả lời gián tiếp: bận gặp khách → không tham dự. "train" là bẫy âm.

@f3_p2_13 p=2 d=2 t=transportation u=TEST
> M UK: How do I get to the convention center?
? _ | listening.wh_question | wrong_wh
* Take the number nine bus.
- It holds two thousand people.
- Last month's convention.
= Hỏi How → cách thức đi.

@f3_p2_14 p=2 d=3 t=office u=TEST
> W UK: Why don't we hold the review meeting on Thursday instead?
? _ | listening.suggestion |
* Thursday works for me.
- Because the review was positive.
- I met him last Thursday.
= "Why don't we" là lời đề nghị, không hỏi lý do.

@f3_p2_15 p=2 d=3 t=finance u=TEST
> M CA: What's the budget for the new website?
? _ | listening.wh_question | wrong_wh
* We haven't decided yet.
- It looks very modern.
- The web designer from Boston.
= Trả lời gián tiếp: chưa quyết định.

@f3_p2_16 p=2 d=2 t=travel u=TEST
> W CA: Is there a pharmacy near the hotel?
? _ | listening.yes_no |
* Yes, right across the street.
- I booked two nights.
- A farm in the countryside.
= Hỏi Yes/No → "Yes" + vị trí. "farm" là bẫy âm.

@f3_p2_17 p=2 d=3 t=events u=TEST
> M AU: The caterers are arriving at four, right?
? _ | listening.tag_question |
* Actually, they changed it to three.
- Four dozen sandwiches.
- They're delicious.
= Đính chính thông tin thời gian.

@f3_p2_18 p=2 d=3 t=office u=TEST
> W US: Should I print the agenda or just e-mail it?
? _ | listening.choice |
* E-mail is fine.
- At the front desk.
- No, it's on page two.
= Câu hỏi lựa chọn → chọn e-mail.

@f3_p2_19 p=2 d=3 t=manufacturing u=TEST
> M UK: Whose turn is it to inspect the equipment?
? _ | listening.wh_question | wrong_wh
* Daniel's, I believe.
- It's working fine now.
- Every Monday.
= Hỏi Whose → của ai.

@f3_p2_20 p=2 d=4 t=office u=TEST
> W AU: I can't find the file for the Henley account.
? _ | listening.statement |
* Mark was using it this morning.
- They opened a new account.
- That's a fine idea.
= Phản hồi gián tiếp: gợi ý ai đang giữ hồ sơ.

@f3_p2_21 p=2 d=3 t=retail u=TEST
> M CA: How much is the shipping fee?
? _ | listening.wh_question | wrong_wh
* It's free for orders over fifty dollars.
- By express mail.
- The ship arrived late.
= Hỏi How much → giá. "ship" là bẫy âm.

@f3_p2_22 p=2 d=4 t=hr u=TEST
> W UK: Didn't Ms. Rivera retire last month?
? _ | listening.negative_question |
* No, she's staying until December.
- Yes, the tires were replaced.
- A retirement party.
= Đính chính: chưa nghỉ hưu. "tires/retirement" là bẫy âm và từ liên quan.

@f3_p2_23 p=2 d=4 t=office u=TEST
> M AU: When will the new laptops be delivered?
? _ | listening.wh_question | indirect
* The supplier hasn't confirmed.
- Yes, they're very light.
- To the IT department.
= Trả lời gián tiếp: nhà cung cấp chưa xác nhận.

@f3_p2_24 p=2 d=4 t=marketing u=TEST
> W CA: Do you want to review the survey results today?
? _ | listening.yes_no | indirect
* My schedule's full until Friday.
- About three hundred people.
- I viewed it yesterday.
= Trả lời gián tiếp: lịch kín → không phải hôm nay.

@f3_p2_25 p=2 d=4 t=office u=TEST
> M UK: Let's reserve a larger room for the workshop.
? _ | listening.suggestion |
* How many people signed up?
- It's in the shop window.
- I'll work on it.
= Phản hồi bằng câu hỏi lại để quyết định.

// Part 3 — 13 conversations
@f3_p3_01 p=3 d=3 t=office u=TEST
> M US: Hi, Karen. The printer on our floor is showing an error message again. Do you know who I should call?
> W UK: The technician from Delta Office Services usually handles it. Her number is on the sign next to the machine.
> M US: Thanks. I need to print the slides for my two o'clock meeting.
> W UK: If it's urgent, you can use the printer on the third floor. It's working fine.
? What problem does the man mention? | listening.problem | word_repeat
* Some equipment is malfunctioning.
- A meeting has been moved to two o'clock.
- Some slides contain an error.
- A technician did not call him back.
= Máy in "showing an error message" → thiết bị trục trặc (diễn đạt lại). B, C, D lặp từ "two o'clock", "slides", "technician" nhưng sai nội dung.
? According to the woman, where is the contact information posted? | listening.detail | word_repeat
* Beside the machine
- On the third floor
- In the technician's e-mail
- On the meeting slides
= "on the sign next to the machine". B lặp "third floor" — đó là chỗ có máy in khác.
? What does the woman suggest the man do if he is in a hurry? | listening.suggestion | word_repeat
* Go to another floor
- Call Delta Office Services
- Postpone his presentation
- Print fewer slides
= "If it's urgent, you can use the printer on the third floor." B là việc gọi kỹ thuật viên, không phải gợi ý khi gấp.

@f3_p3_02 p=3 d=2 t=dining u=TEST
> W US: Good evening, Bella Cucina. How can I help you?
> M CA: Hi, I'd like to book a table for six people this Saturday at seven.
> W US: I'm sorry, we're fully booked at seven. We do have a table at eight thirty, though.
> M CA: That's a bit late. Could we sit on the patio at seven instead?
> W US: The patio is open, yes. I'll put you down for seven. May I have your name?
? Why is the man calling? | listening.purpose |
* To make a reservation
- To order food for delivery
- To complain about a meal
- To ask about a job
= Đặt bàn cho sáu người.
? What problem does the woman mention? | listening.problem |
* A time is not available.
- The restaurant is closing early.
- The patio is under repair.
- A menu item is sold out.
= Bảy giờ đã kín chỗ.
? Where will the man's group most likely sit? | listening.inference |
* Outdoors
- In a private room
- Near the kitchen
- At the bar
= Họ chọn patio (ngoài trời) lúc bảy giờ.

@f3_p3_03 p=3 d=2 t=hr u=TEST
> M UK: Lisa, have you finished reviewing the applications for the sales manager position?
> W AU: Almost. I've narrowed it down to four candidates. Two of them have a lot of international experience.
> M UK: Good. Our new clients are mostly overseas, so that's important. Can we start interviews next week?
> W AU: Yes. I'll contact the candidates this afternoon to arrange times.
? What are the speakers discussing? | listening.main_idea |
* Hiring a manager
- Training new staff
- Opening an overseas office
- Meeting new clients
= Họ xem xét hồ sơ vị trí quản lý bán hàng.
? Why does the man say international experience is important? | listening.reason |
* Many clients are in other countries.
- The company is moving abroad.
- The manager will travel every week.
- The job requires a second language.
= "Our new clients are mostly overseas".
? What will the woman do this afternoon? | listening.next_action |
* Contact some candidates
- Post a job advertisement
- Interview an applicant
- Meet with a client
= Liên hệ ứng viên để hẹn giờ.

@f3_p3_04 p=3 d=4 t=retail u=TEST
> W CA: Hi, I ordered a dining table from your Web site two weeks ago, and it still hasn't arrived.
> M AU: I'm sorry about that. Could you give me your order number?
> W CA: Sure, it's 4-7-2-9. I was told it would be delivered last Friday.
> M AU: I see the problem. The table was sent to your old address. I can arrange a new delivery for tomorrow at no charge, or give you a full refund.
> W CA: Tomorrow is fine. I really need it for a dinner this weekend.
? What is the woman's problem? | listening.problem | word_repeat
* A purchase was not delivered.
- She entered the wrong order number.
- A dinner reservation was canceled.
- She paid a delivery charge by mistake.
= Bàn đặt hai tuần chưa tới. B, C, D lặp "order number", "dinner", "charge".
? What caused the problem? | listening.reason | word_repeat
* An item was shipped to an outdated address.
- The woman's order number was incorrect.
- A delivery truck broke down last Friday.
- The Web site listed the wrong date.
= "The table was sent to your old address." C lặp "last Friday" — chỉ là ngày dự kiến giao.
? What does the woman decide to do? | listening.next_action | rejected_option
* Have the item brought tomorrow
- Get a full refund
- Change her delivery address online
- Hold a dinner on a different weekend
= "Tomorrow is fine." B là lựa chọn người đàn ông đưa ra nhưng cô không chọn.

@f3_p3_05 p=3 d=3 t=travel u=TEST
> M CA: Hi, I'm checking in. My name is Adam Novak. I have a reservation for three nights.
> W US: Welcome, Mr. Novak. I see you requested a room with a view of the harbor. I'm afraid those rooms are all taken tonight.
> M CA: Oh, that's disappointing. I booked weeks ago.
> W US: I apologize. I can move you to a harbor-view room tomorrow, and tonight's breakfast will be complimentary.
> M CA: All right, that sounds fair.
? Where is the conversation taking place? | listening.location |
* At a hotel
- At an airport
- At a travel agency
- At a harbor office
= Đang làm thủ tục nhận phòng.
? Why is the man disappointed? | listening.reason |
* He cannot get the room he requested.
- His reservation was canceled.
- The price is higher than expected.
- The breakfast is not included.
= Phòng hướng cảng đã hết.
? What does the woman offer? | listening.offer |
* A free meal
- A discount on parking
- A late checkout
- A larger room tonight
= Bữa sáng miễn phí.

@f3_p3_06 p=3 d=3 t=manufacturing u=TEST
> W UK: Raj, the packaging machine on line two stopped again this morning. That's the third time this week.
> M US: I know. The maintenance team said a sensor needs to be replaced, but the part won't arrive until Thursday.
> W UK: We have a big order due Friday. Can we move some of the work to line three?
> M US: That's possible. I'll ask the night shift supervisor if her team can run line three for a few extra hours.
? What problem are the speakers discussing? | listening.problem |
* A machine keeps stopping.
- An order was canceled.
- A shipment arrived damaged.
- Some workers are absent.
= Máy đóng gói dừng nhiều lần.
? When will the part arrive? | listening.detail |
* On Thursday
- On Wednesday
- On Friday
- Next week
= "won't arrive until Thursday".
? What will the man most likely do next? | listening.next_action |
* Speak with a supervisor
- Repair a sensor himself
- Call the client
- Order a new machine
= Hỏi trưởng ca đêm.

@f3_p3_07 p=3 d=4 t=finance u=TEST
> M AU: Hello, this is Peter from Greenway Bank. I'm calling about the business loan application you submitted.
> W CA: Oh, yes. Is there a problem?
> M AU: Not a problem, but we need a copy of your company's tax return from last year before we can approve it.
> W CA: I see. My accountant has it. I'll ask her to e-mail it to you today.
> M AU: Great. Once we receive it, the approval usually takes two business days.
? Why is the man calling? | listening.purpose | word_repeat
* To ask for additional paperwork
- To explain why a loan was rejected
- To offer a lower interest rate
- To report a problem with a tax payment
= Cần bản khai thuế năm trước. Ông nói rõ "Not a problem" → B, D sai; D lặp "tax".
? What will the woman most likely do next? | listening.next_action | wrong_speaker
* Contact a financial professional
- Visit the bank in person
- E-mail the man a loan application
- Wait two business days
= "I'll ask her (accountant) to e-mail it." C lặp "e-mail" nhưng người gửi là kế toán và gửi bản khai thuế.
? According to the man, what happens after the bank receives the document? | listening.detail | time_shift
* A decision will be made within a few days.
- The woman's accountant will be contacted.
- A new application must be submitted.
- The loan amount will be increased.
= "approval usually takes two business days".

@f3_p3_08 p=3 d=4 t=events u=TEST
g: Room Booking — Friday
g| Room | Capacity
g| Maple Room | 20
g| Cedar Room | 40
g| Oak Hall | 80
g| Pine Hall | 150
> W AU: We need a room for the product launch on Friday. How many people have registered?
> M UK: Sixty-five so far, and a few more will probably sign up.
> W AU: Then let's book the smallest room that can hold everyone, with some extra space.
> M UK: Okay. I'll also ask the hotel to set up a stage and a microphone.
? What event are the speakers planning? | listening.main_idea |
* A product launch
- A job fair
- A training course
- A retirement party
= "the product launch on Friday".
? Look at the graphic. Which room will the speakers most likely book? | listening.graphic | d=4
* Oak Hall
- Maple Room
- Cedar Room
- Pine Hall
= 65+ người → phòng nhỏ nhất đủ chỗ là Oak Hall (80).
? What will the man ask the hotel to do? | listening.request |
* Set up some equipment
- Provide lunch
- Lower the price
- Send a contract
= Sân khấu và micro.

@f3_p3_09 p=3 d=4 t=transportation u=TEST
> M CA: Did you hear that the city is closing Bridge Street for repairs next month?
> W UK: Yes. That's the road most of our delivery trucks use to reach the warehouse.
> M CA: Exactly. The drivers will have to take the highway, which adds about fifteen minutes to each trip.
> W UK: Then we'd better tell our customers that deliveries may be a little later than usual. I'll draft an e-mail now.
? What will happen next month? | listening.detail |
* A street will be closed.
- A warehouse will move.
- New trucks will arrive.
- A highway will open.
= Phố Bridge đóng cửa để sửa.
? What does the man say about the highway? | listening.detail |
* It will make trips longer.
- It has heavy traffic.
- It is being repaired too.
- It charges a toll.
= Thêm khoảng 15 phút mỗi chuyến.
? What will the woman do next? | listening.next_action |
* Write a message to customers
- Call the city office
- Talk to the drivers
- Change a delivery schedule
= Soạn e-mail cho khách hàng.

@f3_p3_10 p=3 d=4 t=office u=TEST
> W US: Hi, Sam. Hi, Grace. Thanks for coming. As you know, we're moving to the new office on Elm Avenue next month.
> M AU: Yes. Will we be able to choose our desks?
> W US: Each team will get its own area. Grace, I'd like you to coordinate with the movers.
> W CA: Sure. Should I send everyone a packing checklist?
> W US: That would be helpful. Please send it by Friday.
? What are the speakers mainly discussing? | listening.main_idea |
* Preparations for a relocation
- The layout of a new team area
- Hiring a moving company
- A deadline for a project report
= Chuyển văn phòng tới Elm Avenue tháng sau. B, C chỉ là chi tiết.
? What does the man want to know? | listening.detail | wrong_speaker
* Whether staff can pick their own workspaces
- When the movers will arrive
- Where Elm Avenue is located
- Who will coordinate the move
= "Will we be able to choose our desks?" D là việc giao cho Grace.
? What does Grace offer to do? | listening.offer | wrong_speaker
* Distribute a list to her colleagues
- Choose desks for each team
- Find a new office location
- Sign a contract with the movers
= "Should I send everyone a packing checklist?" — gửi trước thứ Sáu.

@f3_p3_11 p=3 d=4 t=marketing u=TEST
g: Customer Survey — Top Complaints
g| Complaint | Responses
g| Long wait times | 42%
g| High prices | 27%
g| Limited menu | 19%
g| Parking | 12%
> M UK: I've got the results from our customer survey. Not surprisingly, most people complained about waiting too long.
> W AU: We're hiring two more cooks next month, so that should help. What about the second biggest complaint?
> M UK: That one's harder. We can't really reduce costs right now.
> W AU: Maybe we could offer a lunch special at a lower price. Let's discuss it with the owner on Monday.
? Where do the speakers most likely work? | listening.inference |
* At a restaurant
- At a parking garage
- At a supermarket
- At a hotel
= Đầu bếp, thực đơn → nhà hàng.
? Look at the graphic. Which complaint does the man say is harder to solve? | listening.graphic | d=4
* High prices
- Long wait times
- Limited menu
- Parking
= Phàn nàn lớn thứ hai là giá cao (27%).
? What does the woman suggest? | listening.suggestion |
* Offering a cheaper lunch option
- Hiring more servers
- Expanding the menu
- Closing on Mondays
= Món trưa đặc biệt giá thấp hơn.

@f3_p3_12 p=3 d=3 t=technology u=TEST
> W CA: Hi, I'm calling from Room 412. The Internet connection isn't working on my laptop.
> M US: I'm sorry. We updated our network this morning. Did you enter the new password?
> W CA: No, I didn't know about a new one.
> M US: It's printed on the card on your desk. If that doesn't work, I'll send someone up.
? What problem does the woman report? | listening.problem |
* She cannot connect to the Internet.
- Her laptop is broken.
- Her room is too noisy.
- She lost her room key.
= Không kết nối được Internet.
? What happened this morning? | listening.detail |
* A network was updated.
- A room was cleaned.
- A card was replaced.
- A laptop was delivered.
= "We updated our network this morning."
? What does the man say about the password? | listening.detail |
* It is on a card.
- It was sent by e-mail.
- It will change tomorrow.
- It is at the front desk.
= In trên tấm thẻ trên bàn.

@f3_p3_13 p=3 d=4 t=office u=TEST
> M AU: Jenny, are you going to the conference in Denver next month?
> W UK: I'd like to, but I'm not sure the department can pay for it this year.
> M AU: Actually, the company announced it will cover travel for anyone presenting a paper.
> W UK: Really? Then I'll submit the research I did on customer behavior. When's the deadline?
> M AU: The end of this week, I think. Check the conference website.
? What is the woman concerned about? | listening.problem |
* The cost of attending
- The length of a flight
- The topic of a presentation
- The weather in Denver
= Không chắc phòng có chi trả không.
? What did the company announce? | listening.detail |
* It will pay travel costs for presenters.
- It will open an office in Denver.
- It will hire more researchers.
- It will hold its own conference.
= Chi trả đi lại cho người trình bày.
? What does the man suggest the woman do? | listening.suggestion |
* Look at a website
- Call the organizers
- Ask her manager
- Book a flight now
= "Check the conference website."

// Part 4 — 10 talks
@f3_p4_01 p=4 d=2 t=retail u=TEST
> W US: Attention, shoppers. Thank you for visiting Fairview Market. For the next thirty minutes, all fresh bakery items are twenty percent off. That includes breads, cakes, and our famous blueberry muffins. Also, don't forget that our store will close early tonight, at seven o'clock, for inventory. We'll reopen at the regular time tomorrow morning.
? Where is the announcement being made? | listening.location |
* At a grocery store
- At a bakery school
- At a restaurant
- At a farm
= "Fairview Market", bánh mì, bánh ngọt.
? What is being offered for thirty minutes? | listening.detail |
* A discount on baked goods
- Free coffee samples
- A cooking demonstration
- A gift card
= Giảm 20% đồ bánh.
? Why will the store close early? | listening.reason |
* To count its stock
- To clean the floors
- For a holiday
- For a staff meeting
= "for inventory" → kiểm kê hàng.

@f3_p4_02 p=4 d=3 t=office u=TEST
> M UK: Hi, Melissa, it's Ken from the IT department. I'm calling about the new laptop you requested. It arrived this morning, and I've installed all the software you need. I can bring it to your desk at around three, but I'll need about twenty minutes to transfer your files from the old computer. If three o'clock isn't convenient, please call me back at extension 245.
? Why is the speaker calling? | listening.purpose | word_repeat
* To arrange the handover of some equipment
- To report a problem with some software
- To ask the listener to return an old computer
- To request a new extension number
= Laptop mới đã sẵn sàng, sẽ mang tới lúc ba giờ. B lặp "software", D lặp "extension".
? Why will the speaker need twenty minutes? | listening.reason | word_repeat
* To copy data from another device
- To install some programs
- To set up a new desk
- To test a printer
= "transfer your files from the old computer". B: phần mềm đã cài xong ("I've installed").
? What should the listener do if three o'clock is not convenient? | listening.request |
* Telephone the speaker
- Come to the IT department
- Pick up the laptop herself
- Reply by e-mail
= "please call me back at extension 245".

@f3_p4_03 p=4 d=3 t=transportation u=TEST
> W AU: Good morning, passengers. This is your captain speaking. We're currently flying at thirty-five thousand feet, and we expect to land in Toronto about ten minutes ahead of schedule. The weather there is cloudy with a temperature of twelve degrees. In a few minutes, our cabin crew will come through the cabin with a selection of drinks and snacks. Please keep your seat belt fastened while you're seated.
? Who is the speaker? | listening.speaker |
* A pilot
- A tour guide
- A travel agent
- A flight attendant
= "This is your captain speaking."
? What does the speaker say about the arrival? | listening.detail |
* It will be early.
- It will be delayed.
- It will be at a different airport.
- It will be bumpy.
= Sớm khoảng mười phút.
? What will happen in a few minutes? | listening.next_action |
* Refreshments will be served.
- A movie will begin.
- The plane will land.
- Forms will be handed out.
= Phục vụ đồ uống và đồ ăn nhẹ.

@f3_p4_04 p=4 d=3 t=hr u=TEST
> M CA: Welcome to your first day at Northfield Engineering. I'm Robert, and I manage the human resources team. This morning, you'll complete some paperwork and receive your ID badges. After lunch, your supervisors will take you on a tour of your departments. Before we start, I'd like each of you to introduce yourself and tell us which team you've joined.
? Who most likely are the listeners? | listening.audience |
* New employees
- Visiting clients
- Job applicants
- Department supervisors
= Ngày đầu đi làm.
? What will the listeners do after lunch? | listening.detail |
* Tour their departments
- Receive ID badges
- Complete some forms
- Attend a safety class
= Giám sát dẫn đi tham quan phòng ban.
? What are the listeners asked to do now? | listening.request |
* Introduce themselves
- Sign a contract
- Watch a video
- Choose a team
= Tự giới thiệu.

@f3_p4_05 p=4 d=4 t=media u=TEST
> W UK: You're listening to Business Today on Radio 88. Our guest this afternoon is Dr. Henry Cole, an economist who has just published a book on small businesses in rural areas. In it, he explains how online tools have helped village shops reach customers around the world. After the interview, Dr. Cole will take questions from listeners, so call us at 555-0188.
? Who is Henry Cole? | listening.detail | word_repeat
* A researcher who studies the economy
- The owner of a village shop
- The host of Business Today
- A developer of online tools
= "an economist". B, C, D lặp "village shops", "Business Today", "online tools".
? According to the speaker, what does the book describe? | listening.detail | word_repeat
* How technology has expanded the market for small rural stores
- How large companies compete with village shops
- How radio stations attract new listeners
- How to start a business in a big city
= Công cụ trực tuyến giúp cửa hàng làng tiếp cận khách toàn cầu.
? What will happen after the interview? | listening.next_action | time_shift
* The audience can talk to the guest.
- Dr. Cole will sign copies of his book.
- A new program will begin.
- The book will be published.
= Dr. Cole nhận câu hỏi của thính giả. D: sách "has just published" — đã xuất bản.

@f3_p4_06 p=4 d=3 t=facilities u=TEST
> M AU: Good afternoon, everyone. This is a reminder from building management. On Saturday, the elevators in the east wing will be shut down from eight A.M. to four P.M. for routine maintenance. During that time, please use the elevators in the west wing. If you are expecting a delivery that day, let the front desk know so we can direct the courier. Thank you for your patience.
? What is the purpose of the announcement? | listening.purpose |
* To announce a maintenance closure
- To introduce a new building manager
- To explain a parking policy
- To describe a fire drill
= Thang máy cánh đông ngừng để bảo trì.
? What are listeners asked to use on Saturday? | listening.request |
* Other elevators
- The stairs
- A side entrance
- The loading dock
= Thang máy cánh tây.
? Why should listeners contact the front desk? | listening.reason |
* If they are expecting a delivery
- If they need a parking pass
- If they will work late
- If they lose their key
= Báo lễ tân nếu có hàng giao.

@f3_p4_07 p=4 d=4 t=events u=TEST
g: Festival Stages
g| Stage | Location
g| Stage A | North Gate
g| Stage B | Lakeside
g| Stage C | Food Court
g| Stage D | Main Square
> W CA: Welcome to the Riverside Music Festival! Just a quick change to today's program. Because of the strong wind near the lake, the four o'clock jazz performance has been moved from the lakeside stage to the stage in the main square. All other performances will go ahead as planned. Remember that free water is available at the information tent near the north gate.
? What has caused a change? | listening.reason |
* The weather
- A late performer
- A sound problem
- A large crowd
= Gió mạnh gần hồ.
? Look at the graphic. Where will the jazz performance take place? | listening.graphic | d=4
* Stage D
- Stage A
- Stage B
- Stage C
= Chuyển sang sân khấu quảng trường chính → Stage D.
? What does the speaker say is available near the north gate? | listening.detail |
* Free water
- Festival T-shirts
- Discount tickets
- A first-aid station
= Nước miễn phí tại lều thông tin.

@f3_p4_08 p=4 d=4 t=manufacturing u=TEST
> M US: Okay, team, before the shift begins, I want to share some good news. Last month, our factory went thirty days without a single safety incident. That's a new record for us. To celebrate, the company will provide lunch for everyone on Friday. I also want to remind you that the new safety glasses have arrived. Please pick up a pair from the supply room before you start work today.
? What is the speaker mainly announcing? | listening.main_idea | word_repeat
* A milestone in workplace safety
- The arrival of new machines
- A change to the shift schedule
- The opening of a supply room
= 30 ngày không sự cố — kỷ lục. B, C, D lặp "arrived", "shift", "supply room".
? How will the company celebrate? | listening.detail |
* By providing a meal for employees
- By giving employees a day off
- By awarding a cash bonus
- By holding a party next month
= "the company will provide lunch for everyone on Friday".
? What are listeners asked to do before starting work? | listening.request | word_repeat
* Collect some protective gear
- Report any safety incidents
- Clean the supply room
- Sign up for Friday's lunch
= Lấy kính bảo hộ ở phòng vật tư. C, D lặp "supply room", "Friday".

@f3_p4_09 p=4 d=4 t=finance u=TEST
> W US: Thanks for joining this quarterly meeting. I'm happy to report that our sales rose eight percent compared to last quarter, mainly because of strong demand for our home fitness equipment. However, shipping costs have also increased. So, starting next month, we'll be working with a new delivery company that offers better rates. I'll pass out a handout with the details now.
? According to the speaker, why did sales increase? | listening.reason |
* A product line was popular.
- Prices were lowered.
- A new store opened.
- Advertising was expanded.
= Nhu cầu thiết bị tập thể dục tại nhà.
? What problem does the speaker mention? | listening.problem |
* Higher shipping costs
- Fewer customers
- A shortage of staff
- Late payments
= Chi phí vận chuyển tăng.
? What will the speaker do next? | listening.next_action |
* Distribute a document
- Show a video
- Introduce a guest
- Answer questions
= Phát tài liệu.

@f3_p4_10 p=4 d=4 t=travel u=TEST
g: Tour Schedule
g| Time | Stop
g| 9:30 | Old Town Hall
g| 11:00 | Art Museum
g| 12:30 | Lunch at Harbor Café
g| 2:00 | Botanical Garden
> M UK: Good morning, and welcome aboard the City Highlights tour. I'm Leo, your guide for today. Before we set off, one change: the art museum is closed this morning for a private event, so we'll visit it after lunch instead of the garden. We'll see the garden at eleven. Please remember to take your belongings with you whenever we leave the bus.
? Who is the speaker? | listening.speaker |
* A tour guide
- A bus driver
- A museum curator
- A restaurant owner
= "I'm Leo, your guide for today."
? Look at the graphic. What time will the group visit the art museum? | listening.graphic | d=4
* At 2:00
- At 9:30
- At 11:00
- At 12:30
= Bảo tàng chuyển sang sau bữa trưa, thay vườn → 2:00.
? What does the speaker remind the listeners to do? | listening.request |
* Take their belongings with them
- Buy tickets in advance
- Stay with the group
- Return by noon
= Mang theo đồ đạc khi rời xe.
