// Full test 11 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f11_p1_01 p=1 d=1 t=office u=TEST img=f11_p1_01.jpg
img: A large potted plant sits in a deep stone window opening. Carved wooden screens can be seen behind it. No one is in the picture.
? _ | listening.photo_state | person_absent
* A plant has been placed in a window opening.
- A woman is watering a plant.
- Some curtains are being hung.
- A window is being repaired.
= Không có người → loại câu hành động. Chậu cây đặt ở hốc cửa sổ.
~ potted plant, window

@f11_p1_02 p=1 d=2 t=transportation u=TEST img=f11_p1_02.jpg
img: An orange van is parked next to the curb on a sunny street lined with trees. A taxi sign stands on a pole by the sidewalk. Two people are walking far down the sidewalk.
? _ | listening.photo_state |
* A vehicle is parked beside a sidewalk.
- A driver is opening a van door.
- Some trees are being planted.
- Passengers are boarding a bus.
= Xe van đậu sát lề. Không ai mở cửa xe, trồng cây hay lên xe buýt.
~ curb, sidewalk

@f11_p1_03 p=1 d=2 t=general u=TEST img=f11_p1_03.jpg
img: A wooden picnic table and benches are covered with thick snow. Bare trees and a lake are in the background. No one is there.
? _ | listening.photo_state | person_absent
* Snow has covered a picnic table.
- Some people are clearing away snow.
- A table is being carried outside.
- Children are playing in the snow.
= Không có người. Tuyết phủ kín bàn picnic.
~ picnic table, cover

@f11_p1_04 p=1 d=3 t=general u=TEST img=f11_p1_04.jpg
img: A round metal table with curved benches stands on the ground in a forest. Dry leaves cover the ground, and fallen tree trunks lie nearby. No one is there.
? _ | listening.photo_state | person_absent
* Some seating has been set up in a wooded area.
- Some leaves are being raked into a pile.
- A man is sitting at a table.
- Some trees are being cut down.
= Không có người. Bàn ghế được đặt trong rừng.
~ wooded area, fallen leaves

@f11_p1_05 p=1 d=3 t=transportation u=TEST img=f11_p1_05.jpg
img: A gray bicycle with a front rack and a brown seat is locked to a short metal post on a paved sidewalk. No one is with it.
? _ | listening.photo_state | person_absent
* A bicycle has been secured to a post.
- A cyclist is riding along the sidewalk.
- A bicycle is being repaired.
- Some bicycles are lying on the ground.
= Xe đạp được khóa vào cột. Không có người.
~ secure, rack

@f11_p1_06 p=1 d=4 t=transportation u=TEST img=f11_p1_06.jpg
img: Several bicycles are parked in two-level metal racks under a building. A yellow post stands at the edge of the pavement, and a sign is on the wall.
? _ | listening.photo_state | person_absent
* Some bicycles have been stored on racks.
- Some people are unlocking their bicycles.
- A rack is being installed on a wall.
- Bicycles are being loaded onto a truck.
= Xe đạp xếp trên giá hai tầng. Không có người.
~ rack, store

// Part 2 — 25 question-response items
@f11_p2_01 p=2 d=1 t=office u=TEST
> W US: Where should I leave the signed contracts?
? _ | listening.wh_question | wrong_wh
* In the tray on Ms. Park's desk.
- By three o'clock.
- Yes, I signed them.
= Hỏi Where → nơi để.

@f11_p2_02 p=2 d=1 t=travel u=TEST
> M UK: When does the shuttle to the airport leave?
? _ | listening.wh_question | wrong_wh
* Every half hour.
- From the front entrance.
- About twenty dollars.
= Hỏi When → thời gian.

@f11_p2_03 p=2 d=1 t=hr u=TEST
> W AU: Who's training the new interns this week?
? _ | listening.wh_question | wrong_wh
* Daniel from accounting.
- In the training room.
- For two weeks.
= Hỏi Who → người.

@f11_p2_04 p=2 d=1 t=dining u=TEST
> M CA: Did you enjoy the grilled salmon?
? _ | listening.yes_no | word_repeat
* It was cooked perfectly.
- I'll have the salmon, please.
- Yes, we booked a table.
= Hỏi có thích món cá không → khen món ăn. B lặp từ salmon.

@f11_p2_05 p=2 d=2 t=retail u=TEST
> W US: Why is the store closing early today?
? _ | listening.wh_question | word_repeat
* There's a staff meeting at five.
- It closes at nine on weekdays.
- The store across the street.
= Hỏi Why → lý do.

@f11_p2_06 p=2 d=2 t=office u=TEST
> M AU: How many chairs do we need for the workshop?
? _ | listening.wh_question | wrong_wh
* About thirty, I think.
- They're in the storage room.
- It starts at ten.
= Hỏi How many → số lượng.

@f11_p2_07 p=2 d=2 t=events u=TEST
> W UK: Should we hold the reception indoors or on the terrace?
? _ | listening.choice |
* It might rain this evening.
- Yes, we should.
- About fifty guests.
= Câu hỏi lựa chọn; đáp gián tiếp: có thể mưa → nên ở trong nhà.

@f11_p2_08 p=2 d=2 t=technology u=TEST
> M US: Could you help me set up the projector?
? _ | listening.request |
* Sure, I'll be there in a minute.
- It was a great presentation.
- The project is due Friday.
= Lời nhờ → đồng ý. C bẫy projector/project.

@f11_p2_09 p=2 d=2 t=shipping u=TEST
> W CA: Has the shipment from Chicago arrived yet?
? _ | listening.yes_no |
* It's being unloaded now.
- I've never been to Chicago.
- Ship it by express mail.
= Đang được dỡ → đã đến.

@f11_p2_10 p=2 d=2 t=finance u=TEST
> M UK: Which bank do you use for the company account?
? _ | listening.wh_question | wrong_wh
* The one on Harbor Street.
- A checking account.
- I'll pay in cash.
= Hỏi Which bank.

@f11_p2_11 p=2 d=3 t=management u=TEST
> W US: I thought the budget meeting was scheduled for today.
? _ | listening.statement |
* It was moved to Thursday.
- The budget is quite large.
- Yes, I'll schedule it.
= Câu trần thuật → đính chính: đã dời sang thứ Năm.

@f11_p2_12 p=2 d=3 t=housing u=TEST
> M AU: Isn't the apartment on Elm Street still available?
? _ | listening.negative_question |
* Someone signed the lease yesterday.
- It's a two-bedroom unit.
- Yes, on the third floor.
= Câu hỏi phủ định → đã có người ký hợp đồng.

@f11_p2_13 p=2 d=3 t=marketing u=TEST
> W UK: Why don't we advertise on the radio this time?
? _ | listening.suggestion |
* That's a good idea.
- Because it was too loud.
- The advertisement was printed.
= Lời đề nghị "Why don't we...?" → đồng ý. B bẫy dùng Because.

@f11_p2_14 p=2 d=3 t=office u=TEST
> M CA: How did the client like the proposal?
? _ | listening.wh_question |
* She wants a few changes.
- I'll propose it next week.
- He likes coffee.
= Hỏi ý kiến khách → muốn sửa vài chỗ.

@f11_p2_15 p=2 d=3 t=transportation u=TEST
> W AU: The train to Boston is running thirty minutes late.
? _ | listening.statement |
* Then let's get a coffee while we wait.
- It runs every hour.
- I trained for a month.
= Trần thuật → phản hồi hợp lý. C bẫy train.

@f11_p2_16 p=2 d=3 t=hr u=TEST
> M US: Do you know if Ms. Romero accepted the job offer?
? _ | listening.indirect_question |
* She's starting next Monday.
- The office is on the fifth floor.
- No, I didn't offer it.
= Câu hỏi gián tiếp → cô ấy bắt đầu làm thứ Hai tới (đã nhận).

@f11_p2_17 p=2 d=3 t=retail u=TEST
> W US: Where can I find the batteries?
? _ | listening.wh_question |
* We just sold the last pack.
- They last about a year.
- At the checkout.
= Trả lời gián tiếp: vừa bán hết. C nghe giống nơi chốn nhưng không phải nơi để pin.

@f11_p2_18 p=2 d=4 t=events u=TEST
> M UK: You're going to the trade show in Denver, aren't you?
? _ | listening.tag_question |
* I haven't decided yet.
- It was a great show.
- Denver is in Colorado.
= Câu hỏi đuôi → chưa quyết định.

@f11_p2_19 p=2 d=4 t=office u=TEST
> W CA: Would you mind reviewing my report before I send it?
? _ | listening.request |
* I'm leaving for a meeting, actually.
- Yes, I sent it already.
- The review was positive.
= Từ chối khéo: sắp đi họp.

@f11_p2_20 p=2 d=4 t=dining u=TEST
> M AU: Who recommended this restaurant?
? _ | listening.wh_question | wrong_wh
* It was in a travel magazine.
- I'd recommend the soup.
- Around seven o'clock.
= Trả lời gián tiếp: thấy trên tạp chí du lịch.

@f11_p2_21 p=2 d=4 t=technology u=TEST
> W UK: Why won't the printer connect to my laptop?
? _ | listening.wh_question |
* The IT team is updating the network.
- Print two copies, please.
- Yes, it's a new laptop.
= Lý do: IT đang cập nhật mạng.

@f11_p2_22 p=2 d=4 t=management u=TEST
> M US: Let's ask Mr. Grant to lead the new project.
? _ | listening.suggestion |
* He's already managing three others.
- The project was successful.
- I'll lead you to his office.
= Phản đối gián tiếp: ông ấy đã quản lý ba dự án.

@f11_p2_23 p=2 d=4 t=finance u=TEST
> W AU: Are the travel expenses paid by the company or by the client?
? _ | listening.choice |
* It depends on the contract.
- I traveled by train.
- Yes, they are.
= Câu hỏi lựa chọn → tùy hợp đồng.

@f11_p2_24 p=2 d=5 t=office u=TEST
> M CA: When will the new carpet be installed?
? _ | listening.wh_question |
* Didn't you get the facilities e-mail?
- In the main lobby.
- A dark blue color.
= Trả lời bằng câu hỏi ngược: thông tin đã có trong e-mail.

@f11_p2_25 p=2 d=5 t=retail u=TEST
> W US: Haven't we sold out of the medium sizes?
? _ | listening.negative_question |
* More are arriving this afternoon.
- The medium is fine, thanks.
- She's a salesperson.
= Câu hỏi phủ định → sẽ có thêm hàng chiều nay.

// Part 3 — 13 conversations (2 three-speaker, graphics at 11-13)
@f11_p3_01 p=3 d=2 t=office u=TEST
> M US: Excuse me, Tara. My security badge isn't opening the door to the supply room. Is yours working?
> W UK: Mine works fine. Yours might have expired. They're only valid for one year.
> M US: That makes sense. I got it last March. Where do I get a new one?
> W UK: The security desk in the lobby issues them. Bring a photo ID and it only takes a few minutes.
? What problem does the man mention? | listening.problem |
* He cannot open a door.
- He lost his photo ID.
- The supply room is empty.
- The lobby is closed.
= Thẻ an ninh không mở được cửa phòng vật tư.
? What does the woman say about the badges? | listening.detail |
* They are valid for a limited time.
- They are made in the supply room.
- They cost a small fee.
- They must be worn at all times.
= "They're only valid for one year."
? What does the woman tell the man to bring? | listening.request |
* Identification with a photo
- His old badge
- A signed form
- A letter from his manager
= "Bring a photo ID".
~ security badge, expire

@f11_p3_02 p=3 d=2 t=dining u=TEST
> W CA: Golden Crust Bakery. How can I help you?
> M AU: Hi, I'd like to order a cake for my colleague's farewell party on Thursday. It needs to serve about thirty people.
> W CA: Our large sheet cake would work. Would you like a message written on it?
> M AU: Yes, "Good luck, Nadia." Could you deliver it to my office by noon?
> W CA: We only deliver on weekends, I'm afraid, but you can pick it up any time after nine.
? Why is the man calling? | listening.purpose |
* To order a cake
- To book a party room
- To change a delivery address
- To complain about an order
= Đặt bánh cho tiệc chia tay.
? What will be written on the cake? | listening.detail |
* A farewell message
- The company's name
- A birthday greeting
- The date of the party
= "Good luck, Nadia."
? What problem does the woman mention? | listening.problem |
* Deliveries are not available on weekdays.
- The cake is too small.
- The bakery opens late.
- A message is too long.
= Chỉ giao hàng cuối tuần.
~ farewell, sheet cake

@f11_p3_03 p=3 d=3 t=hr u=TEST
> W US: Kevin, Linda, thanks for meeting with me. We need to plan the orientation for the six new sales associates.
> M UK: I can lead the product training on the first morning.
> W AU: And I'll show them the customer database in the afternoon.
> W US: Great. I'll be at a conference that week, though. Could one of you welcome them on Monday?
> M UK: Sure, I'll do it. I'll also order lunch for everyone.
? What are the speakers mainly discussing? | listening.main_idea |
* Training for new employees
- A sales conference
- A customer complaint
- A database problem
= Kế hoạch định hướng cho sáu nhân viên mới.
? Why will the first woman be unavailable? | listening.reason |
* She will be attending a conference.
- She will be on vacation.
- She will be interviewing candidates.
- She will be visiting a client.
= "I'll be at a conference that week."
? What does the man agree to do? | listening.offer |
* Welcome the new staff
- Update a database
- Book a conference room
- Lead an afternoon session
= "Sure, I'll do it" + đặt bữa trưa.
~ orientation, associate

@f11_p3_04 p=3 d=3 t=retail u=TEST
> M CA: Hello, I bought this jacket here last week, but the zipper broke the first time I wore it.
> W US: I'm sorry about that. Do you have your receipt?
> M CA: I do. I'd like to exchange it for the same jacket in a different color, if possible.
> W US: Let me check. Hmm, we only have it in black right now, but we can order the green one for you. It would arrive in three days.
? What problem does the man have? | listening.problem |
* An item is damaged.
- He was charged twice.
- He lost his receipt.
- A delivery was late.
= Khóa kéo bị hỏng.
? What does the man want to do? | listening.request |
* Exchange a product
- Get a full refund
- Speak to a manager
- Have the zipper repaired
= Đổi áo khác màu.
? What does the woman offer to do? | listening.offer |
* Order an item
- Give a discount
- Repair the jacket
- Deliver the jacket to his home
= Đặt áo màu xanh, ba ngày có hàng.
~ zipper, exchange

@f11_p3_05 p=3 d=3 t=technology u=TEST
> W AU: Martin, have you tried the new scheduling app the company introduced?
> M US: Yes, but I can't figure out how to share my calendar with my team.
> W AU: Oh, there's a button at the top right. It's easy to miss.
> M US: I'll take a look. By the way, are you going to the IT workshop on Thursday? They're explaining all the features.
> W AU: I'd like to, but I have a client call at that time.
? What are the speakers talking about? | listening.main_idea |
* A new software application
- A team schedule change
- A client meeting
- A broken computer
= Ứng dụng lên lịch mới.
? What does the man have trouble doing? | listening.problem |
* Sharing a calendar
- Downloading an app
- Finding a workshop room
- Contacting the IT team
= "I can't figure out how to share my calendar."
? Why will the woman miss the workshop? | listening.reason |
* She has a call with a client.
- She already knows the app.
- She is leaving on a trip.
- She was not invited.
= Có cuộc gọi với khách hàng lúc đó.
~ feature, figure out

@f11_p3_06 p=3 d=3 t=travel u=TEST
> M UK: Excuse me, I'm supposed to be on the flight to Lisbon, but the screen says it's been canceled.
> W CA: Yes, sir, there's a mechanical problem with the plane. We can put you on the next flight, which leaves at six this evening.
> M UK: Six? I have a dinner meeting in Lisbon at seven.
> W CA: Well, there's also a flight from Terminal B in an hour, with another airline.
> M UK: I'll take that one.
? Where most likely are the speakers? | listening.location |
* At an airport
- At a train station
- At a hotel
- At a travel agency
= Chuyến bay bị hủy, quầy hãng.
? Why was the flight canceled? | listening.reason |
* There is a problem with an airplane.
- The weather is bad.
- There are not enough passengers.
- A crew member is sick.
= "a mechanical problem with the plane".
? At 6 P.M., what does the man imply when he says, "I have a dinner meeting in Lisbon at seven"? | listening.implied_meaning | d=5
* The six o'clock flight will arrive too late.
- He wants to change his meeting time.
- He needs a restaurant recommendation.
- He would like a meal on the flight.
= Bay lúc 6 giờ sẽ không kịp bữa tối lúc 7 giờ ở Lisbon.
~ mechanical, terminal

@f11_p3_07 p=3 d=3 t=manufacturing u=TEST
> W US: Paul, the packaging machine on line three stopped again this morning.
> M AU: That's the second time this week. Did you call the manufacturer?
> W US: I did. They can't send a technician until Monday.
> M AU: We can't wait that long. We have to ship the Harper order on Friday.
> W US: What if we move some of the work to line two? It's been running at half capacity.
> M AU: Good thinking. I'll tell the supervisors now.
? What problem are the speakers discussing? | listening.problem |
* A machine keeps breaking down.
- An order was shipped to the wrong address.
- A supervisor is absent.
- Line two is not working.
= Máy đóng gói dây chuyền 3 lại dừng.
? What does the woman suggest? | listening.suggestion |
* Moving production to another line
- Canceling the Harper order
- Buying a new machine
- Asking staff to work on Monday
= Chuyển bớt việc sang dây chuyền 2.
? What will the man do next? | listening.next_action |
* Speak with some supervisors
- Call the manufacturer
- Repair the machine
- Contact a customer
= "I'll tell the supervisors now."
~ capacity, technician

@f11_p3_08 p=3 d=3 t=marketing u=TEST
> M CA: Hi, Grace. Did you see the survey results for our new juice line?
> W UK: I did. Customers love the flavors, but many said the bottles are hard to open.
> M CA: That's a concern. The packaging company says changing the cap design would cost a lot.
> W UK: Well, we'll lose customers if they can't open the product.
> M CA: True. I'll ask them for a cost estimate and present it at Monday's meeting.
? What product are the speakers discussing? | listening.detail |
* Juice
- Coffee
- Bottled water
- Snacks
= "our new juice line".
? What did customers complain about? | listening.problem |
* The packaging is difficult to open.
- The flavors are too sweet.
- The price is too high.
- The bottles are too small.
= Chai khó mở.
? What does the man say he will do? | listening.next_action |
* Request a price estimate
- Conduct another survey
- Change suppliers
- Lower the price
= Xin dự toán chi phí và trình bày hôm thứ Hai.
~ survey, packaging, cap

@f11_p3_09 p=3 d=4 t=housing u=TEST
> W CA: Hello, this is Mei Lin in apartment 4C. The heater in my living room isn't working.
> M US: I'm sorry to hear that. I can send our maintenance worker this afternoon. Will you be home?
> W CA: I'm working until six. Can he come tomorrow morning instead?
> M US: He's off tomorrow, I'm afraid. But I can let him in with the master key if you give permission.
> W CA: That's fine. Thanks.
? Why is the woman calling? | listening.purpose |
* To report a problem with a heater
- To pay her rent
- To ask about a parking space
- To request a new key
= Máy sưởi phòng khách hỏng.
? What problem does the woman mention? | listening.problem |
* She will not be home this afternoon.
- Her key is not working.
- Her apartment is too small.
- The maintenance worker was rude.
= Làm việc đến 6 giờ.
? What does the woman agree to? | listening.detail |
* Letting a worker enter her apartment
- Paying a repair fee
- Buying a new heater
- Staying home tomorrow
= Đồng ý cho dùng chìa khóa tổng để vào.
~ heater, master key

@f11_p3_10 p=3 d=4 t=events u=TEST
> M UK: Lisa, Ahmed, the caterer just called about Saturday's anniversary dinner. They're short of staff.
> W US: Oh no. How many servers can they send?
> M UK: Only four instead of six.
> M AU: My cousin runs a staffing agency. They might have people available.
> W US: That would help. Ahmed, could you call her today?
> M AU: Sure. I'll do it right after this meeting.
? What event are the speakers preparing for? | listening.main_idea |
* An anniversary dinner
- A product launch
- A trade show
- A retirement party
= "Saturday's anniversary dinner".
? Why does the first man say, "Only four instead of six"? | listening.implied_meaning | d=5
* To explain that there will not be enough servers
- To correct the number of guests
- To suggest a smaller event
- To complain about the price
= Nhà cung cấp tiệc thiếu người phục vụ.
? What will the second man do after the meeting? | listening.next_action |
* Contact a relative
- Call the caterer
- Change the menu
- Interview servers
= Gọi cho em họ điều hành công ty cung cấp nhân sự.
~ caterer, staffing agency

@f11_p3_11 p=3 d=4 t=office u=TEST
g: Conference Rooms — 3rd Floor
g| Room | Seats | Equipment
g| Room A | 6 | TV screen
g| Room B | 10 | Projector
g| Room C | 12 | Projector
g| Room D | 20 | Projector
> W AU: I need to book a room for the budget review next Tuesday. There'll be eleven of us.
> M CA: Do you need a projector?
> W AU: Yes, Ms. Ortiz will be showing slides.
> M CA: OK. Then the smallest room that works for you is available. I'll book it now. And I'll send a calendar invitation to everyone.
? Look at the graphic. Which room will the man most likely book? | listening.graphic | d=4
* Room C
- Room A
- Room B
- Room D
= 11 người + máy chiếu → phòng nhỏ nhất phù hợp là C (12 chỗ).
? Who will show slides? | listening.detail |
* Ms. Ortiz
- The man
- The woman
- A client
= "Ms. Ortiz will be showing slides."
? What will the man send? | listening.next_action |
* A calendar invitation
- A budget report
- Some slides
- A room key
= Gửi lời mời trên lịch cho mọi người.
~ budget review, projector

@f11_p3_12 p=3 d=4 t=shipping u=TEST
g: Shipping Options
g| Service | Delivery | Price
g| Economy | 7 days | $12
g| Standard | 4 days | $20
g| Express | 2 days | $35
g| Overnight | 1 day | $60
> M US: Hi, I need to send these samples to a client in Seattle. They need them for a presentation on Friday.
> W UK: Today's Tuesday, so if you want them there before Friday, you should choose a two-day service.
> M US: Hmm, that's a bit expensive. Is there anything cheaper that would still arrive on time?
> W UK: Not really. The next option takes four days.
> M US: All right, I'll go with the one you recommended.
? Why does the man need to send samples? | listening.reason |
* A client needs them for a presentation.
- A client wants to return them.
- He is entering a contest.
- He is moving to Seattle.
= Khách cần cho buổi thuyết trình thứ Sáu.
? Look at the graphic. How much will the man pay? | listening.graphic | d=4
* $35
- $12
- $20
- $60
= Chọn dịch vụ hai ngày → Express 35 đô.
? What does the man say about the recommended service? | listening.detail |
* It is costly.
- It is not available.
- It is too slow.
- It is for overseas shipping only.
= "that's a bit expensive".
~ sample, overnight

@f11_p3_13 p=3 d=5 t=travel u=TEST
g: City Walking Tours
g| Tour | Start | Length
g| Old Town | 9:00 A.M. | 2 hours
g| Riverside | 11:00 A.M. | 1.5 hours
g| Art District | 1:00 P.M. | 2 hours
g| Night Lights | 7:00 P.M. | 1 hour
> W US: Hi, I'd like to sign up for a walking tour tomorrow. I'm attending a conference in the morning, but I'm free after lunch.
> M AU: Sure. We have one that starts early in the afternoon. It visits several galleries.
> W US: Perfect. I love art. Do I need to bring anything?
> M AU: Just comfortable shoes. And since you're in town for a conference, you can get ten percent off with your conference badge.
? Why is the woman in the city? | listening.reason |
* To attend a conference
- To visit an art gallery
- To meet a friend
- To give a presentation
= "I'm attending a conference in the morning."
? Look at the graphic. Which tour will the woman most likely take? | listening.graphic | d=4
* Art District
- Old Town
- Riverside
- Night Lights
= Rảnh sau bữa trưa, thích nghệ thuật → Art District lúc 1 giờ chiều.
? How can the woman get a discount? | listening.detail |
* By showing a badge
- By booking online
- By joining as a member
- By coming with a group
= Giảm 10% khi xuất trình thẻ hội nghị.
~ walking tour, badge

// Part 4 — 10 talks (implied meaning in talks 1-8, graphics at 9-10)
@f11_p4_01 p=4 d=2 t=retail u=TEST
> W US: Attention, shoppers. Our store will be closing in fifteen minutes. Please bring your final purchases to the registers at the front of the store. Our self-checkout machines are already closed for the evening, so please use a staffed register. Tomorrow we open at eight A.M., an hour earlier than usual, for our spring sale. Thank you for shopping at Greenleaf Home.
? Where is the announcement being made? | listening.location |
* In a store
- In an airport
- In a library
- In a hotel
= "Attention, shoppers ... Greenleaf Home".
? What are listeners asked to do? | listening.request |
* Use registers with employees
- Leave through a side door
- Return carts to the parking lot
- Sign up for a membership
= Máy tự thanh toán đã đóng → dùng quầy có nhân viên.
? What will happen tomorrow? | listening.detail |
* The store will open early.
- New self-checkout machines will be installed.
- The store will close at noon.
- A sale will end.
= Mở lúc 8 giờ, sớm hơn thường lệ một tiếng.
~ register, self-checkout

@f11_p4_02 p=4 d=3 t=office u=TEST
> M UK: Hi, Jenna, it's Oliver from facilities. I'm calling about the new desks for your team. The delivery company just told me the desks won't arrive until next Friday, not this Wednesday as planned. I know your team is moving into the new space on Monday. Well, there are some spare desks in the storage room on the basement level. They're not new, but they're in good condition. Let me know how many you need, and I'll have them brought up.
? Why is the speaker calling? | listening.purpose |
* To report a delivery delay
- To schedule a meeting
- To request a room key
- To order new chairs
= Bàn mới đến trễ.
? Why does the speaker say, "there are some spare desks in the storage room"? | listening.implied_meaning | d=5
* To offer a temporary solution
- To complain about a lack of space
- To ask the listener to clean the room
- To explain why the delivery is late
= Gợi ý dùng bàn dự phòng tạm thời trong lúc chờ.
? What does the speaker ask the listener to do? | listening.request |
* Tell him how many desks are needed
- Move into the new space early
- Call the delivery company
- Inspect the storage room
= "Let me know how many you need".
~ spare, facilities

@f11_p4_03 p=4 d=3 t=media u=TEST
> W AU: Good morning, and welcome to Business Today on Radio 88. This morning, we're talking about the growing number of people who work from home. My guest is Dr. Samuel Price, who has studied remote workers for over ten years. His new book, The Home Office, comes out this week. Later in the show, Dr. Price will answer questions from listeners, so call in with yours. But first, let's hear the latest traffic report.
? What is the topic of the program? | listening.main_idea |
* Working from home
- Building a home office
- Traffic in the city
- Starting a business
= Số người làm việc tại nhà tăng.
? Who is Dr. Price? | listening.detail |
* A researcher and author
- A radio host
- A business owner
- A traffic reporter
= Nghiên cứu hơn mười năm, có sách mới.
? What will listeners hear next? | listening.next_action |
* A traffic report
- An interview
- A book reading
- Listener questions
= "But first, let's hear the latest traffic report."
~ remote worker, call in

@f11_p4_04 p=4 d=3 t=travel u=TEST
> M CA: Welcome aboard the Coastal Express to Portland. We'll be departing in about five minutes. The café car is located in the middle of the train and will open once we leave the station. Please note that seats in car five are reserved for passengers with first-class tickets. If you're traveling with large bags, please store them in the racks at the end of each car. Our trip today should take about three hours.
? Where most likely are the listeners? | listening.location |
* On a train
- On a ship
- On a bus
- On an airplane
= "Coastal Express ... café car ... train".
? What is mentioned about car five? | listening.detail |
* It is for first-class passengers.
- It has a café.
- It is closed today.
- It has extra luggage space.
= Ghế toa 5 dành cho vé hạng nhất.
? What are listeners with large bags asked to do? | listening.request |
* Put them in a storage area
- Check them at a counter
- Pay an extra fee
- Keep them under their seats
= Để vào giá cuối mỗi toa.
~ café car, rack

@f11_p4_05 p=4 d=3 t=hr u=TEST
> W UK: Before we finish today's staff meeting, I have an announcement. As many of you know, Raj Mehta is retiring at the end of this month after twenty-five years with us. We're planning a small party for him next Friday afternoon. Susan is collecting money for a gift, so if you'd like to contribute, please see her by Wednesday. And I know it's a busy week, but believe me, Raj will notice who's there.
? What is the purpose of the announcement? | listening.purpose |
* To announce a retirement celebration
- To introduce a new manager
- To explain a new policy
- To schedule a training session
= Tiệc chia tay ông Raj nghỉ hưu.
? What should listeners do if they want to contribute to a gift? | listening.detail |
* Speak to Susan
- Send an e-mail to Raj
- Sign a card
- Go to the front desk
= "please see her by Wednesday".
? What does the speaker imply when she says, "Raj will notice who's there"? | listening.implied_meaning | d=5
* She hopes many people will attend.
- Raj does not like large parties.
- Raj will check the guest list.
- Attendance is required.
= Ngụ ý muốn mọi người cố gắng đến dự.
~ retire, contribute

@f11_p4_06 p=4 d=3 t=finance u=TEST
> M US: Hello, Ms. Chen. This is Robert from Westside Bank. I'm calling about your application for a small business loan. We've reviewed most of the documents, but we still need a copy of your business license. Once we receive it, we can make a decision within three business days. You can upload the document through our Web site or bring it to any branch. If you have questions, call me at 555-0137.
? What did Ms. Chen apply for? | listening.detail |
* A loan
- A credit card
- A business license
- A job at the bank
= Khoản vay doanh nghiệp nhỏ.
? What does the speaker need? | listening.request |
* A copy of a document
- A signature on a form
- A payment
- A new address
= Bản sao giấy phép kinh doanh.
? According to the speaker, what will happen after the bank receives the document? | listening.detail |
* A decision will be made soon.
- A meeting will be scheduled.
- A fee will be charged.
- An account will be closed.
= Quyết định trong ba ngày làm việc.
~ business license, upload

@f11_p4_07 p=4 d=4 t=manufacturing u=TEST
> W CA: Good morning, everyone, and welcome to Norland Furniture. I'm Erica, and I'll be guiding your tour of our factory today. We'll start in the design studio, where our team creates new products. Then we'll walk through the cutting area. It does get loud in there, so we'll give you ear protection before we go in. At the end of the tour, you'll be able to visit our showroom, where all products are fifteen percent off for tour participants.
? Who most likely is the speaker? | listening.speaker |
* A tour guide
- A furniture designer
- A store manager
- A safety inspector
= "I'll be guiding your tour of our factory".
? Why will listeners be given ear protection? | listening.reason |
* An area is noisy.
- It is a company rule for visitors.
- They will operate machines.
- They will hear a presentation.
= Khu cắt rất ồn.
? What is offered to tour participants? | listening.detail |
* A discount on products
- A free lunch
- A design class
- A souvenir chair
= Giảm 15% ở phòng trưng bày.
~ showroom, ear protection

@f11_p4_08 p=4 d=4 t=events u=TEST
> M AU: Thank you all for coming to tonight's fundraising dinner for the Lakeview Children's Library. Thanks to your generosity, we've already raised twelve thousand dollars toward our goal of fifteen thousand. The money will pay for new computers and a reading program. Now, our silent auction closes at nine o'clock, and there are some wonderful items still available. The weekend at the Pine Lodge resort, for example, has only one bid so far. Enjoy your dinner!
? What is the purpose of the event? | listening.purpose |
* To raise money for a library
- To open a new resort
- To celebrate a library's anniversary
- To thank volunteers
= Gây quỹ cho thư viện thiếu nhi.
? What will the money be used for? | listening.detail |
* Computers and a program
- A new building
- Staff salaries
- Book shelves
= Máy tính mới và chương trình đọc sách.
? Why does the speaker say, "has only one bid so far"? | listening.implied_meaning | d=5
* To encourage listeners to bid on an item
- To explain why the auction is closing
- To complain about the resort
- To announce the winner
= Khuyến khích mọi người đặt giá cho món đó.
~ fundraising, silent auction, bid

@f11_p4_09 p=4 d=4 t=transportation u=TEST
g: Route 8 Bus Schedule — Weekdays
g| Stop | First Bus | Last Bus
g| Central Station | 6:00 A.M. | 11:00 P.M.
g| City Hall | 6:10 A.M. | 11:10 P.M.
g| Riverside Mall | 6:25 A.M. | 11:25 P.M.
g| Airport | 6:50 A.M. | 11:50 P.M.
> W US: This is a service announcement from City Transit. Starting Monday, Route 8 buses will no longer stop at City Hall, because of construction on Main Street. Passengers who normally board at that stop should walk two blocks to the temporary stop on Grant Avenue. The construction is expected to last six weeks. All other stops on Route 8 will remain the same. For more information, visit our Web site.
? Why is a change being made? | listening.reason |
* Because of road construction
- Because of low ridership
- Because a bus broke down
- Because of a holiday
= Thi công trên Main Street.
? Look at the graphic. Which stop will buses no longer use? | listening.graphic | d=4
* The one with a first bus at 6:10 A.M.
- The one with a first bus at 6:00 A.M.
- The one with a first bus at 6:25 A.M.
- The one with a first bus at 6:50 A.M.
= Bỏ trạm City Hall → chuyến đầu 6:10.
? How long will the change last? | listening.detail |
* About six weeks
- Two days
- One month
- Until further notice
= "expected to last six weeks".
~ temporary stop, board

@f11_p4_10 p=4 d=5 t=marketing u=TEST
g: Customer Survey — Most Requested Features
g| Feature | Percent
g| Longer battery life | 42%
g| Lighter weight | 27%
g| Larger screen | 19%
g| Water resistance | 12%
> M UK: Let's look at the results of our customer survey on the Volta tablet. As you can see, the top request by far was longer battery life. Our engineers say that's already planned for next year's model. So today I'd like to focus on the second most popular request. Reducing the tablet's weight would make it easier to carry, and I think it could really help us in the student market. I'd like each of you to come up with one idea for this by next Monday.
? What product is the speaker discussing? | listening.main_idea |
* A tablet computer
- A mobile phone
- A camera
- A watch
= "the Volta tablet".
? Look at the graphic. Which feature does the speaker want to focus on? | listening.graphic | d=4
* Lighter weight
- Longer battery life
- Larger screen
- Water resistance
= Yêu cầu phổ biến thứ hai → nhẹ hơn (27%).
? What are the listeners asked to do? | listening.request |
* Suggest an idea
- Survey more customers
- Contact the engineers
- Visit a school
= Mỗi người nghĩ một ý tưởng trước thứ Hai.
~ survey, feature
