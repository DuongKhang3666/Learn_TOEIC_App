// Full test 1 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f1_p1_01 p=1 d=1 t=office u=TEST img=f1_p1_01.jpg
img: A woman wearing glasses is typing on a keyboard in front of a large computer monitor. A window is behind the desk.
? _ | listening.photo_action |
* She's using a computer.
- She's cleaning a window.
- She's putting on her glasses.
- She's carrying a monitor.
= Cô ấy đang gõ bàn phím trước màn hình → "using a computer". Cô ấy đã đeo kính sẵn, không phải đang đeo vào (putting on).
~ keyboard, monitor

@f1_p1_02 p=1 d=1 t=transportation u=TEST img=f1_p1_02.jpg
img: Several bicycles are parked in metal racks on a paved area in a park. No people are in the picture.
? _ | listening.photo_state | person_absent
* Some bicycles have been left in a rack.
- Some people are riding bicycles.
- A bicycle is being repaired.
- A rack is being painted.
= Không có người → loại các câu có hành động. "have been left in a rack" mô tả trạng thái.
~ rack, pavement

@f1_p1_03 p=1 d=2 t=dining u=TEST img=f1_p1_03.jpg
img: Two cups of coffee are on a round table at a sidewalk café. Cars are parked along the street in front of some buildings.
? _ | listening.photo_state | related_object
* Some cups have been placed on a table.
- A waiter is pouring some coffee.
- Some cars are being washed.
- Tables are being carried inside.
= Hai tách cà phê đã được đặt trên bàn (trạng thái). Có cà phê và xe hơi trong ảnh nhưng không ai rót cà phê hay rửa xe.
~ sidewalk café, park (a car)

@f1_p1_04 p=1 d=2 t=facilities u=TEST img=f1_p1_04.jpg
img: A vehicle with a large rotating brush is clearing snow from a road. Snow-covered trees line the road.
? _ | listening.photo_action | related_object
* A vehicle is clearing a road.
- Some trees are being cut down.
- A driver is getting out of a truck.
- A road is being paved.
= Xe có chổi quét đang dọn tuyết trên đường. Cây chỉ phủ tuyết, không bị chặt; tài xế vẫn ở trong xe.
~ clear, snow-covered

@f1_p1_05 p=1 d=3 t=retail u=TEST img=f1_p1_05.jpg
img: Loaves of bread in plastic bags are displayed on a store shelf. Price labels are attached to the edge of the shelf. No one is in the picture.
? _ | listening.photo_state | person_absent
* Some bread has been arranged on a shelf.
- A baker is slicing some bread.
- Some bags are being filled.
- A clerk is putting up price labels.
= Không có người → loại các câu hành động. "has been arranged on a shelf" mô tả trạng thái. Nhãn giá đã gắn sẵn, không ai đang gắn.
~ loaf (loaves), price label

@f1_p1_06 p=1 d=3 t=events u=TEST img=f1_p1_06.jpg
img: A man is speaking into a microphone at a podium. A slide is projected onto a screen beside him, and a projector sits on a table.
? _ | listening.photo_action | related_object
* A man is giving a presentation.
- A man is adjusting a projector.
- A screen is being taken down.
- Some chairs are being stacked.
= Người đàn ông cầm micro nói trước màn chiếu → đang thuyết trình. Máy chiếu có trong ảnh nhưng anh ấy không chỉnh nó.
~ podium, projector

// Part 2 — 25 questions
@f1_p2_01 p=2 d=1 t=office u=TEST
> W US: When does the staff meeting start?
? _ | listening.wh_question | wrong_wh
* At ten thirty, I think.
- In the meeting room upstairs.
- Mostly about the new budget.
= Hỏi When → cần thời gian.

@f1_p2_02 p=2 d=1 t=office u=TEST
> M UK: Who's in charge of ordering supplies?
? _ | listening.wh_question | wrong_wh
* Ms. Park handles that.
- Yes, we need more paper.
- They were delivered on Monday.
= Hỏi Who → cần người: "Ms. Park".

@f1_p2_03 p=2 d=1 t=travel u=TEST
> W AU: Where can I buy a train ticket?
? _ | listening.wh_question | wrong_wh
* From the machine by the entrance.
- About fifteen dollars each way.
- It leaves in twenty minutes.
= Hỏi Where → cần nơi chốn.

@f1_p2_04 p=2 d=2 t=office u=TEST
> M CA: Why was the client meeting moved?
? _ | listening.wh_question | similar_sound
* The client had a scheduling conflict.
- I'll move the boxes later.
- Yes, at two o'clock.
= Hỏi Why → cần lý do. "move the boxes" lặp từ "move" (bẫy).

@f1_p2_05 p=2 d=2 t=retail u=TEST
> W US: How much does the extended warranty cost?
? _ | listening.wh_question | wrong_wh
* It's an extra forty dollars.
- It lasts for two years.
- At the customer service desk.
= Hỏi How much → cần giá. "lasts for two years" trả lời thời hạn.

@f1_p2_06 p=2 d=2 t=hr u=TEST
> M AU: Which candidate did you decide to hire?
? _ | listening.wh_question |
* The one with the marketing background.
- I hired a car for the trip.
- The interviews took all day.
= "Which" → chọn một người cụ thể. "hired a car" là bẫy nghĩa khác của "hire".

@f1_p2_07 p=2 d=2 t=office u=TEST
> W UK: Have you finished the quarterly report?
? _ | listening.yes_no |
* I'm just checking the last few pages.
- Every three months.
- A report on sales figures.
= Trả lời gián tiếp: sắp xong. "Every three months" lấy ý "quarterly" (bẫy).

@f1_p2_08 p=2 d=2 t=facilities u=TEST
> M US: Is the elevator working again?
? _ | listening.yes_no |
* The technician fixed it this morning.
- On the fifth floor.
- I usually take the stairs to work.
= Trả lời gián tiếp "Yes": kỹ thuật viên đã sửa sáng nay.

@f1_p2_09 p=2 d=2 t=dining u=TEST
> W CA: Would you like to sit inside or on the patio?
? _ | listening.choice |
* Outside, since the weather's nice.
- Yes, I would.
- For four people, please.
= Câu hỏi lựa chọn → không trả lời Yes/No; chọn "Outside".

@f1_p2_10 p=2 d=2 t=office u=TEST
> M UK: Could you forward me the signed agreement from Hartley Logistics?
? _ | listening.request |
* Sure, I'll e-mail it right away.
- No, it was a verbal agreement.
- It's on page six of the manual.
= Yêu cầu → đồng ý "Sure, I'll e-mail it".

@f1_p2_11 p=2 d=3 t=office u=TEST
> W US: The copier on the fourth floor keeps jamming this week.
? _ | listening.statement |
* I'll ask a technician to look at it.
- I made twenty copies of it.
- No, it was on the fifth floor.
= Câu trần thuật nêu vấn đề (máy photo kẹt giấy) → phản hồi đưa giải pháp.

@f1_p2_12 p=2 d=3 t=finance u=TEST
> M AU: Didn't we approve this budget last week?
? _ | listening.negative_question |
* Only the first draft.
- The approval form is blue.
- No, it was more than that.
= Câu hỏi phủ định → trả lời "chỉ bản nháp đầu tiên" (tức chưa duyệt bản cuối).

@f1_p2_13 p=2 d=3 t=events u=TEST
> W UK: How many people have registered for the workshop?
? _ | listening.wh_question |
* We're still counting the online forms.
- It's in Room 4B.
- Yes, I registered yesterday.
= Trả lời gián tiếp: chưa đếm xong.

@f1_p2_14 p=2 d=3 t=travel u=TEST
> M CA: You've been to the Seoul office before, haven't you?
? _ | listening.tag_question |
* Twice, actually.
- It opens at nine.
- No, I'm from the office.
= Câu hỏi đuôi → xác nhận "Twice, actually" (đã đến hai lần).

@f1_p2_15 p=2 d=3 t=office u=TEST
> W US: Why don't we take a short break?
? _ | listening.suggestion |
* Good idea, I need some coffee.
- Because it's broken.
- The brakes were replaced.
= "Why don't we…" là lời đề nghị, không hỏi lý do. "Because" và "brakes" là bẫy.

@f1_p2_16 p=2 d=3 t=marketing u=TEST
> M UK: Should we advertise on the radio or online?
? _ | listening.choice |
* Our customers mostly use social media.
- Yes, we should.
- The advertisement was too long.
= Lựa chọn gián tiếp: khách dùng mạng xã hội → chọn online.

@f1_p2_17 p=2 d=3 t=hr u=TEST
> W AU: Who's going to train the new interns?
? _ | listening.wh_question |
* That hasn't been decided yet.
- The train leaves at noon.
- They start on Monday.
= Trả lời "chưa quyết định". "train" (tàu) là bẫy đồng âm.

@f1_p2_18 p=2 d=3 t=shipping u=TEST
> M US: When will the shipment arrive?
? _ | listening.wh_question |
* Let me check the tracking number.
- From our warehouse in Ohio.
- Twenty boxes in total.
= Trả lời gián tiếp: để tôi kiểm tra mã vận đơn.

@f1_p2_19 p=2 d=4 t=office u=TEST
> W CA: I can't find the file for the Tanaka account.
? _ | listening.statement |
* Mr. Ross borrowed it this morning.
- Yes, I can find it.
- A new bank account.
= Phản hồi giải thích tập hồ sơ đang ở đâu.

@f1_p2_20 p=2 d=4 t=office u=TEST
> M AU: Do you know if the new software has been installed?
? _ | listening.indirect_question |
* The IT team is doing it tonight.
- Yes, I know him well.
- It's a soft material.
= Câu hỏi gián tiếp → trả lời về việc cài đặt: tối nay IT sẽ làm.

@f1_p2_21 p=2 d=4 t=dining u=TEST
> W UK: Isn't the restaurant closed on Mondays?
? _ | listening.negative_question |
* Not anymore — they changed their hours.
- I'd like the soup, please.
- It's close to the station.
= Câu hỏi phủ định → "không còn nữa, họ đổi giờ". "close to" là bẫy âm.

@f1_p2_22 p=2 d=4 t=finance u=TEST
> M CA: The invoice hasn't been paid yet.
? _ | listening.statement |
* I'll remind the accounting team.
- It's a voice message.
- A payment of two hundred.
= Câu trần thuật nêu vấn đề → hành động xử lý. "voice" là bẫy âm với "invoice".

@f1_p2_23 p=2 d=4 t=events u=TEST
> W US: Would you mind helping me set up the chairs?
? _ | listening.request |
* Not at all. Where do they go?
- I don't mind the color.
- Yes, they're very comfortable.
= "Would you mind…?" → "Not at all" = đồng ý giúp.

@f1_p2_24 p=2 d=5 t=management u=TEST
> M UK: Where should we hold this year's company retreat?
? _ | listening.wh_question |
* Didn't the committee already choose a place?
- About three days.
- It was a great retreat.
= Trả lời bằng câu hỏi ngược lại (đã có ủy ban chọn rồi). Đây là dạng trả lời gián tiếp.

@f1_p2_25 p=2 d=5 t=office u=TEST
> W AU: How was the training session yesterday?
? _ | listening.wh_question |
* I had to leave before it ended.
- Yes, by train.
- For new employees.
= Trả lời gián tiếp: tôi phải về sớm (nên không đánh giá được).

// Part 3 — 13 conversations
@f1_p3_01 p=3 d=2 t=office u=TEST
> W US: Hi, Tom. Are you going to the training session on the new expense software this afternoon?
> M CA: I wanted to, but a client just asked to move our call to two o'clock. That's exactly when the training starts.
> W US: That's too bad. I heard they're recording it, though. You could watch the video later.
> M CA: Oh, great. I'll ask the trainer to send me the link.
? What are the speakers mainly discussing? | listening.main_idea |
* A training session
- A client's complaint
- A software purchase
- A travel expense report
= Họ nói về buổi đào tạo phần mềm chi phí.
? Why can't the man attend? | listening.reason |
* He has a call with a client.
- He is leaving on a business trip.
- He has already used the software.
- He is not feeling well.
= "a client just asked to move our call to two o'clock".
? What will the man probably do next? | listening.next_action |
* Request a video link
- Reschedule his call
- Install some software
- Visit the trainer's office
= "I'll ask the trainer to send me the link".
~ expense, recording

@f1_p3_02 p=3 d=2 t=retail u=TEST
> M UK: Excuse me, I bought this jacket here last week, but the zipper broke after I wore it twice.
> W AU: I'm sorry to hear that. Do you have your receipt?
> M UK: Yes, here it is. I'd like to exchange it for the same jacket in the same size, if possible.
> W AU: Let me check our stock room. I think we received a new delivery of that style yesterday.
? What problem does the man mention? | listening.problem |
* An item is damaged.
- A price is incorrect.
- A size is too small.
- An order is late.
= "the zipper broke".
? What does the man want to do? | listening.request |
* Get a replacement
- Receive a refund
- Speak to a manager
- Buy a second jacket
= "I'd like to exchange it for the same jacket".
? What does the woman say she will do? | listening.next_action |
* Look for an item in storage
- Repair the zipper
- Call another store
- Print a new receipt
= "Let me check our stock room".
~ zipper, exchange, stock room

@f1_p3_03 p=3 d=3 t=hr u=TEST
> W CA: Raj, I've finished reviewing the applications for the graphic designer position. There are three people I'd like to interview.
> M US: Great. When are you thinking of doing the interviews?
> W CA: Next Tuesday, if possible. But I'd like someone from your team to join me, since they'll be working closely with the new designer.
> M US: Sure. Elena has the most design experience. I'll ask her to clear her schedule.
? What position are the speakers trying to fill? | listening.detail |
* Graphic designer
- Team manager
- Software developer
- Sales associate
= "the graphic designer position".
? Why does the woman want someone from the man's team to attend? | listening.reason |
* They will work with the new employee.
- They wrote the job description.
- They know the candidates personally.
- They need interview practice.
= "since they'll be working closely with the new designer".
? What does the man say about Elena? | listening.detail |
* She is the most experienced in design.
- She will be on vacation next week.
- She recommended one of the candidates.
- She recently joined the company.
= "Elena has the most design experience".
~ application, clear one's schedule

@f1_p3_04 p=3 d=3 t=dining u=TEST
> M AU: Thank you for calling Bella Cucina. How can I help you?
> W UK: Hi, I'd like to book a table for eight people this Saturday at seven. It's for my mother's birthday.
> M AU: Let me see... I'm afraid we're fully booked at seven, but we could seat you at eight thirty.
> W UK: Hmm, that's a bit late for my parents. I'll have to call my family and get back to you.
? Why is the woman calling? | listening.purpose |
* To make a reservation
- To order a birthday cake
- To ask about the menu
- To cancel a booking
= "I'd like to book a table for eight people".
? What problem does the man mention? | listening.problem |
* The requested time is not available.
- The restaurant is closed on Saturday.
- The group is too large.
- The kitchen is being renovated.
= "we're fully booked at seven".
? What does the woman imply when she says, "that's a bit late for my parents"? | listening.implied_meaning | d=4
* She may not accept the offered time.
- Her parents will arrive late.
- She wants a table near the door.
- Her parents prefer a quieter restaurant.
= Ngụ ý giờ 8:30 không phù hợp → có thể không nhận; cô sẽ hỏi gia đình rồi gọi lại.
~ fully booked, get back to

@f1_p3_05 p=3 d=3 t=technology u=TEST
> W US: Kevin, my laptop keeps shutting down when I open large files. I have a presentation for the board tomorrow.
> M UK: It's probably overheating. Those older models have that problem. Can you leave it with me for an hour?
> W US: I really need it to finish my slides.
> M UK: Then take this spare laptop for now. Your files are saved on the company server, so you can open them from any machine.
? What problem does the woman have? | listening.problem |
* Her computer keeps turning off.
- She cannot find her slides.
- Her password does not work.
- The server is down.
= "my laptop keeps shutting down".
? What does the man say is the likely cause? | listening.detail |
* The device is overheating.
- The files are corrupted.
- The battery is old.
- A program needs updating.
= "It's probably overheating".
? What does the man offer the woman? | listening.offer |
* A temporary computer
- A new charger
- Help with her presentation
- Extra storage space
= "take this spare laptop for now".
~ overheating, spare, server

@f1_p3_06 p=3 d=3 t=travel u=TEST
> M1 CA: OK, so the conference in Denver is from June 3 to 5. Have we booked flights yet?
> W US: Not yet. I was waiting to see who else from the sales team is going. Mike, are you coming?
> M2 AU: I am, but I can only stay for the first two days. I have a client visit on the fifth.
> W US: All right. Then I'll book a separate return flight for you on the evening of the fourth.
? What event are the speakers discussing? | listening.main_idea |
* A conference
- A product launch
- A client visit
- A sales training
= "the conference in Denver".
? Why can't Mike stay for the whole event? | listening.reason |
* He has a meeting with a client.
- He is moving to a new office.
- His flight was cancelled.
- He is presenting at another event.
= "I have a client visit on the fifth".
? When will Mike fly home? | listening.detail |
* On June 4
- On June 3
- On June 5
- On June 6
= "a separate return flight for you on the evening of the fourth".
~ separate, return flight

@f1_p3_07 p=3 d=3 t=manufacturing u=TEST
> W AU: Carlos, the quality inspection found scratches on about ten percent of yesterday's phone cases.
> M CA: Ten percent? That's much higher than usual. Did they say which production line?
> W AU: Line 3. The inspector thinks one of the molds might be worn out.
> M CA: Let's stop Line 3 and have maintenance check the molds before we produce anything else.
? What problem are the speakers discussing? | listening.problem |
* Some products are damaged.
- A shipment is delayed.
- An inspector is absent.
- A machine is too noisy.
= "found scratches on about ten percent".
? What does the inspector think caused the problem? | listening.reason |
* A mold needs replacing.
- Workers need more training.
- The materials are low quality.
- The line is running too fast.
= "one of the molds might be worn out".
? What does the man suggest? | listening.suggestion |
* Stopping a production line
- Contacting a supplier
- Hiring more inspectors
- Delaying a delivery
= "Let's stop Line 3".
~ inspection, mold, worn out

@f1_p3_08 p=3 d=3 t=housing u=TEST
> M US: Hi, I'm calling about the apartment on Elm Street. Is it still available?
> W CA: Yes, it is. It's a one-bedroom on the third floor, and it's available from the first of next month.
> M US: Is there parking? I'll need a space for my car.
> W CA: There's a garage behind the building, but spaces cost an extra fifty dollars a month. Would you like to come and see the apartment?
? What is the man interested in? | listening.main_idea |
* Renting an apartment
- Selling a car
- Buying a house
- Repairing a garage
= Hỏi về căn hộ trên phố Elm.
? What does the man ask about? | listening.detail |
* Parking
- Pets
- Utilities
- Furniture
= "Is there parking?"
? What does the woman say about the garage? | listening.detail |
* It costs extra.
- It is full.
- It is being repaired.
- It is in front of the building.
= "spaces cost an extra fifty dollars a month".
~ available, garage

@f1_p3_09r p=3 d=4 t=marketing u=TEST
> W UK: Thanks for joining me, both of you. The client wants the product brochure redesigned before the trade fair on the twelfth.
> M AU: The twelfth? That gives us barely two weeks. Our designers are still finishing the packaging project.
> M2 US: I could take over the brochure layout. I did the last version, so I already have the photos and the brand guidelines.
> W UK: That would help a lot. Kenji, can you check whether the printer can handle a rush order?
> M AU: Sure. Although, you know, the printer's closed every Friday in May.
> W UK: Then let's plan to send the files by Wednesday.
? What are the speakers mainly discussing? | listening.main_idea |
* Preparing a brochure for an event
- Hiring new designers
- Changing a product's packaging
- Attending a printing workshop
= Khách hàng muốn thiết kế lại tờ brochure trước hội chợ thương mại ngày 12.
? Why does one of the men offer to do the layout? | listening.reason |
* He worked on a previous version.
- He has more free time than usual.
- He knows the client personally.
- He designed the trade fair booth.
= "I did the last version, so I already have the photos and the brand guidelines".
? Why does the man say, "the printer's closed every Friday in May"? | listening.implied_meaning | d=5
* To point out that there is less time than expected
- To suggest using a different company
- To explain why an order was cancelled
- To complain about a printing mistake
= Nhà in nghỉ thứ Sáu → thời gian còn ít hơn tưởng; vì vậy người phụ nữ chốt gửi file trước thứ Tư.
~ brochure, trade fair, rush order

@f1_p3_10 p=3 d=4 t=finance u=TEST
> M CA: Sara, I noticed that our office supply costs went up by almost thirty percent this quarter.
> W US: Yes, our usual supplier raised its prices in January. I've been comparing other companies.
> M CA: Have you found a cheaper one?
> W US: Two of them offer lower prices, but only if we sign a one-year contract. I'll send you the details so we can decide together.
? What problem does the man mention? | listening.problem |
* Costs have increased.
- An order was incorrect.
- A supplier went out of business.
- A contract has expired.
= "costs went up by almost thirty percent".
? According to the woman, what is required to get lower prices? | listening.detail |
* Agreeing to a long-term contract
- Ordering larger quantities
- Paying in advance
- Picking up orders in person
= "only if we sign a one-year contract".
? What will the woman send the man? | listening.next_action |
* Information about suppliers
- A list of office supplies
- A signed contract
- A budget report
= "I'll send you the details".
~ supplier, quarter, contract

@f1_p3_11r p=3 d=4 t=events u=TEST
g: Riverside Hall — Room Rates
g| Room | Seats | Price per day
g| Willow Room | 40 | $300
g| Maple Room | 80 | $550
g| Cedar Room | 120 | $700
g| Grand Ballroom | 250 | $1,200
> M US: Hi, I'm organizing a training day for our sales staff next month, and I'm looking at your room rates online.
> W CA: Great. How many people are you expecting?
> M US: About ninety. We'd also like to set up a few tables at the back for coffee and snacks.
> W CA: Then you'll want a room with some extra space. I'd recommend the room just above the size you need. I can e-mail you a booking form right away.
? What is the man planning? | listening.main_idea |
* A training day
- A product launch
- A company dinner
- A job fair
= "I'm organizing a training day for our sales staff".
? Look at the graphic. How much will the man most likely pay per day? | listening.graphic | d=4
* $700
- $300
- $550
- $1,200
= Khoảng 90 người, cần thêm chỗ đặt bàn cà phê → phòng lớn hơn 80 chỗ là Cedar Room (120 chỗ) = $700.
? What will the woman send the man? | listening.next_action |
* A booking form
- A floor plan
- A catering menu
- A receipt
= "I can e-mail you a booking form right away".
~ rate, booking form, snacks

@f1_p3_12r p=3 d=4 t=shipping u=TEST
g: Shipping Options
g| Service | Delivery time | Cost
g| Economy | 7–10 days | $12
g| Standard | 4–5 days | $18
g| Priority | 2 days | $29
g| Overnight | Next day | $45
> W US: Hello, I'd like to send these product samples to a customer in Toronto.
> M UK: Certainly. When do they need to arrive?
> W US: The customer is presenting them at a meeting on Friday, and today's Tuesday. I'd rather not pay for next-day service, though, if I don't have to.
> M UK: Then this option will get them there on Thursday. Could you fill out this customs form while I weigh the box?
? Who most likely is the man? | listening.speaker_identity |
* A shipping clerk
- A customer in Toronto
- A sales manager
- A truck driver
= Anh ta hỏi thời gian giao, cân hộp, đưa tờ khai hải quan → nhân viên dịch vụ vận chuyển.
? Look at the graphic. How much will the woman pay? | listening.graphic | d=4
* $29
- $12
- $18
- $45
= Gửi thứ Ba, cần đến trước thứ Sáu, không muốn dùng dịch vụ qua đêm → Priority (2 ngày, đến thứ Năm) = $29.
? What does the man ask the woman to do? | listening.request |
* Complete a form
- Weigh a package
- Call a customer
- Show some identification
= "Could you fill out this customs form".
~ sample, customs form, weigh

@f1_p3_13r p=3 d=5 t=retail u=TEST
g: Spring Sale — This Week Only
g| Item | Discount
g| Office chairs | 10% off
g| Desks | 15% off
g| Bookshelves | 20% off
g| Lamps | 25% off
> M CA: Excuse me, I saw your spring sale advertisement. I'm furnishing a small home office.
> W AU: Welcome! Is there anything in particular you're looking for?
> M CA: Well, I already bought a desk last month, so I mainly need somewhere to store my files and books.
> W AU: Those are over here. And if you buy one today, we can deliver it tomorrow at no charge.
? Why is the man shopping? | listening.reason |
* He is setting up a home office.
- He is moving to a new city.
- He is replacing a broken desk.
- He is buying a gift.
= "I'm furnishing a small home office".
? Look at the graphic. What discount will the man most likely receive? | listening.graphic | d=5
* 20% off
- 10% off
- 15% off
- 25% off
= Cần chỗ cất hồ sơ và sách → mua kệ sách (Bookshelves) → giảm 20%.
? What does the woman offer? | listening.offer |
* Free delivery
- An extra discount
- A store membership
- Assembly service
= "we can deliver it tomorrow at no charge".
~ furnish, store, at no charge

// Part 4 — 10 talks
@f1_p4_01 p=4 d=2 t=transportation u=TEST
> M US: Attention, passengers. The 4:15 train to Riverside has been delayed by approximately twenty minutes due to a signal problem near Oak Street. We expect it to depart from platform 6 at around 4:35. Passengers traveling to the airport may wish to take the express bus instead, which leaves from the main entrance every fifteen minutes. We apologize for the inconvenience.
? What is the announcement mainly about? | listening.main_idea |
* A train delay
- A platform change
- A ticket price increase
- A new bus route
= Tàu 4:15 bị trễ khoảng 20 phút.
? What caused the problem? | listening.reason |
* A signal problem
- Bad weather
- A staff shortage
- Track repairs
= "due to a signal problem near Oak Street".
? What does the speaker suggest some passengers do? | listening.suggestion |
* Take a bus
- Buy a new ticket
- Go to platform 4
- Wait in the lounge
= Người đi sân bay có thể đi xe buýt tốc hành.
~ approximately, depart

@f1_p4_02 p=4 d=2 t=office u=TEST
> W UK: Hi, Mark. This is Julia from accounting. I'm calling about the expense report you submitted for your trip to Chicago. Everything looks fine, but the receipt for your hotel is missing. Could you scan it and e-mail it to me by Friday? Once I have it, I can process your reimbursement. Thanks.
? Why is the speaker calling? | listening.purpose |
* To request a missing document
- To book a hotel
- To approve a trip
- To explain a new policy
= Thiếu hóa đơn khách sạn.
? What does the speaker ask the listener to do? | listening.request |
* Send a receipt
- Call the hotel
- Fill out a form
- Visit her office
= "Could you scan it and e-mail it to me by Friday?"
? What will happen after the speaker receives the item? | listening.next_action |
* The listener will be paid back.
- A trip will be scheduled.
- A report will be rewritten.
- The listener will get a new card.
= "I can process your reimbursement".
~ reimbursement, submit

@f1_p4_03 p=4 d=3 t=retail u=TEST
> M AU: Looking for a new sofa? Comfort Home Furniture is having its biggest sale of the year this weekend only. All sofas and armchairs are thirty percent off, and dining tables are twenty percent off. Plus, if you spend more than five hundred dollars, we'll deliver your furniture for free. Visit our store on Maple Avenue, open Saturday and Sunday from nine to eight.
? What is being advertised? | listening.main_idea |
* A furniture sale
- A store opening
- A delivery service
- A design class
= Chương trình giảm giá nội thất.
? What discount is offered on dining tables? | listening.detail |
* Twenty percent
- Ten percent
- Thirty percent
- Fifty percent
= "dining tables are twenty percent off".
? How can customers get free delivery? | listening.detail |
* By spending over a certain amount
- By ordering online
- By visiting on Saturday
- By becoming a member
= "if you spend more than five hundred dollars".
~ armchair, delivery

@f1_p4_04 p=4 d=3 t=management u=TEST
> W US: Good morning, everyone. Before we start, I have some good news. Our team's customer satisfaction scores increased by fifteen percent this quarter, the highest in the company. I want to especially thank Leo, who designed the new follow-up e-mail system. To celebrate, lunch will be provided in the break room on Friday. Now, let's look at the agenda for today's meeting.
? Where most likely is the speaker? | listening.speaker_identity |
* At a team meeting
- At a job interview
- At a restaurant
- At a training workshop
= "let's look at the agenda for today's meeting".
? Why does the speaker thank Leo? | listening.reason |
* He created a new system.
- He organized a lunch.
- He hired new staff.
- He led a training session.
= "who designed the new follow-up e-mail system".
? What will happen on Friday? | listening.detail |
* A meal will be served.
- A survey will be sent.
- A report will be due.
- An award will be given.
= "lunch will be provided in the break room on Friday".
~ satisfaction, agenda

@f1_p4_05 p=4 d=3 t=health u=TEST
> M CA: You've reached the Greenway Medical Clinic. Our office is currently closed. Our regular hours are Monday through Friday, eight A.M. to six P.M., and Saturday from nine to noon. If you would like to schedule an appointment, you can also do so through our Web site. If this is a medical emergency, please hang up and call your local emergency number.
? What kind of business recorded the message? | listening.speaker_identity |
* A medical clinic
- A pharmacy
- A fitness center
- An insurance company
= "Greenway Medical Clinic".
? When is the business open on Saturday? | listening.detail |
* In the morning
- All day
- In the afternoon
- In the evening
= "Saturday from nine to noon".
? According to the message, what can listeners do online? | listening.detail |
* Make an appointment
- Pay a bill
- Order medicine
- Speak with a doctor
= "schedule an appointment… through our Web site".
~ appointment, emergency

@f1_p4_06 p=4 d=3 t=travel u=TEST
> W AU: Welcome aboard this afternoon's tour of the historic harbor district. My name is Grace, and I'll be your guide. Our walk will take about ninety minutes. We'll start at the old lighthouse, then visit the maritime museum, and finish at the fish market, where you can try some local seafood. Please stay with the group, and feel free to ask questions at any time.
? Who most likely is the speaker? | listening.speaker_identity |
* A tour guide
- A museum curator
- A fisherman
- A ship captain
= "I'll be your guide".
? How long will the tour last? | listening.detail |
* About an hour and a half
- About thirty minutes
- About two hours
- About one hour
= "about ninety minutes".
? Where will the tour end? | listening.detail |
* At a market
- At a lighthouse
- At a museum
- At a restaurant
= "finish at the fish market".
~ harbor, maritime

@f1_p4_07 p=4 d=4 t=news u=TEST
> M UK: In business news, Atlas Motors announced today that it will build a new electric vehicle factory just outside of Millbrook. The factory is expected to create around two thousand jobs when it opens in three years. Local officials welcomed the news, saying it will bring new life to the area's economy. However, some residents have expressed concerns about increased traffic on the region's roads.
? What is the news report mainly about? | listening.main_idea |
* Plans for a new factory
- A car company's sales results
- A change in local officials
- A new road project
= Atlas Motors sẽ xây nhà máy xe điện mới.
? According to the speaker, what will the project create? | listening.detail |
* Jobs
- Parks
- Housing
- Schools
= "create around two thousand jobs".
? What concern do some residents have? | listening.problem |
* More traffic
- Higher taxes
- Air pollution
- Noise at night
= "concerns about increased traffic".
~ electric vehicle, economy

@f1_p4_08 p=4 d=4 t=events u=TEST
g: Workshop Schedule
g| Time | Session
g| 9:00 | Writing Effective E-mails
g| 10:30 | Time Management
g| 1:00 | Public Speaking
g| 2:30 | Negotiation Skills
> W CA: Good morning and welcome to the Professional Skills Workshop. Before we begin, one quick update. Unfortunately, the trainer for the session right after lunch is stuck at the airport due to a flight delay. So we will switch that session with the last one of the day. Everything else remains the same. Coffee and snacks are available at the back of the room throughout the day.
? What is the purpose of the announcement? | listening.purpose |
* To explain a schedule change
- To introduce a speaker
- To describe a lunch menu
- To ask for volunteers
= Thông báo thay đổi lịch.
? Look at the graphic. Which session will now begin at 2:30? | listening.graphic | d=5
* Public Speaking
- Writing Effective E-mails
- Time Management
- Negotiation Skills
= Phiên ngay sau bữa trưa (1:00, Public Speaking) đổi chỗ với phiên cuối (2:30) → Public Speaking chuyển sang 2:30.
? What does the speaker say about refreshments? | listening.detail |
* They are available all day.
- They will be served at noon.
- They cost extra.
- They are in another room.
= "Coffee and snacks are available… throughout the day".
~ trainer, refreshments

@f1_p4_09 p=4 d=4 t=hr u=TEST
> M US: Hello, everyone, and welcome to your first day at Brightwater Insurance. I'm Sam from Human Resources. This morning, you'll complete some paperwork and receive your employee ID cards. After lunch, your managers will take you to your departments and introduce you to your teams. Please note that your ID card is needed to enter the building, so keep it with you at all times.
? Who is the audience for this talk? | listening.audience |
* New employees
- Insurance customers
- Department managers
- Job applicants
= "welcome to your first day".
? What will the listeners do in the afternoon? | listening.detail |
* Meet their coworkers
- Complete paperwork
- Get their ID cards
- Take a tour of the city
= Sau bữa trưa quản lý sẽ giới thiệu họ với nhóm.
? Why should listeners keep their ID cards with them? | listening.reason |
* They are needed to enter the building.
- They are used to pay for lunch.
- They show their department.
- They will be checked by managers.
= "your ID card is needed to enter the building".
~ paperwork, department

@f1_p4_10 p=4 d=5 t=technology u=TEST
> W UK: Hi, Raymond, it's Olivia. I've just finished testing the new version of our mobile app. Most of the features work well, but the payment page still loads very slowly on older phones. I know the launch is scheduled for next Monday. Well, our biggest customers mostly use newer devices. Still, I'd like to discuss this with the developers tomorrow before we make a final decision. Let me know when you're free.
? What has the speaker just finished doing? | listening.detail |
* Testing an application
- Buying a new phone
- Meeting with customers
- Writing a report
= "I've just finished testing the new version of our mobile app".
? What problem does the speaker mention? | listening.problem |
* A page loads slowly.
- A launch was cancelled.
- A payment was rejected.
- Some customers complained.
= "the payment page still loads very slowly on older phones".
? Why does the speaker say, "our biggest customers mostly use newer devices"? | listening.implied_meaning | d=5
* To suggest the problem may not be serious
- To recommend buying new phones
- To explain why sales have increased
- To propose delaying the launch
= Khách hàng lớn dùng máy mới → lỗi trên máy cũ có thể không quá nghiêm trọng.
~ launch, developer
