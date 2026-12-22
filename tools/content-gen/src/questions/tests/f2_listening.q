// Full test 2 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f2_p1_01 p=1 d=1 t=dining u=TEST img=f2_p1_01.jpg
img: Plates of sliced bread and bowls of salad have been set out on a table. A cup is near the edge of the table.
? _ | listening.photo_state | person_absent
* Some food has been served on plates.
- Some bread is being sliced.
- A woman is pouring some tea.
- Some dishes are being washed.
= Bánh mì đã được cắt sẵn và bày trên đĩa (trạng thái). Không có ai đang cắt, rót hay rửa.
~ slice, bowl

@f2_p1_02 p=1 d=1 t=office u=TEST img=f2_p1_02.jpg
img: Several people are sitting around a table in a meeting room. Most of them are working on laptops.
? _ | listening.photo_action |
* They're seated around a table.
- They're shaking hands.
- A woman is writing on a board.
- Some laptops are being packed into bags.
= Mọi người đang ngồi quanh bàn, dùng laptop. Không ai bắt tay, viết bảng hay cất laptop.
~ meeting room, laptop

@f2_p1_03 p=1 d=2 t=transportation u=TEST img=f2_p1_03.jpg
img: Two taxi vans and a car are parked in a line along a curb in front of a building. No passengers are visible.
? _ | listening.photo_state | person_absent
* Some vehicles are parked in a line.
- Passengers are getting into taxis.
- A driver is loading luggage.
- A road is being repaired.
= Không có người; xe xếp hàng dọc lề đường.
~ curb, line up

@f2_p1_04 p=1 d=2 t=facilities u=TEST img=f2_p1_04.jpg
img: A man is working on an electrical box mounted on a brick wall. Several meters are attached to the wall next to it.
? _ | listening.photo_action | related_object
* He's working on some electrical equipment.
- He's climbing a ladder.
- He's painting a brick wall.
- He's reading a meter aloud.
= Anh ấy đang sửa hộp điện trên tường gạch. Tường gạch và đồng hồ điện có trong ảnh nhưng anh ấy không sơn tường hay đọc số.
~ electrical box, mount

@f2_p1_05 p=1 d=3 t=retail u=TEST img=f2_p1_05.jpg
img: Vegetables are piled in plastic crates at a crowded outdoor market. Shoppers are walking between the stalls.
? _ | listening.photo_state |
* Produce is being sold at an outdoor market.
- The market stalls are empty.
- Crates are being loaded onto a truck.
- Shoppers are waiting at a bus stop.
= Chợ ngoài trời đông người, rau củ trong thùng nhựa → đang được bán. Chợ không vắng, không ai chất thùng lên xe.
~ produce, crate

@f2_p1_06 p=1 d=3 t=events u=TEST img=f2_p1_06.jpg
img: Rows of white folding chairs have been set up in a large hall. Some chairs have labels on them. No one is seated.
? _ | listening.photo_state | person_absent
* Some seating has been arranged in rows.
- An audience is watching a show.
- Some chairs are being folded up.
- Workers are setting up a stage.
= Không có người → loại các câu hành động. Ghế đã được xếp thành hàng (trạng thái "has been arranged").
~ folding chair, row

// Part 2 — 25 questions
@f2_p2_01 p=2 d=1 t=office u=TEST
> M US: Where did you put the stapler?
? _ | listening.wh_question | wrong_wh
* In the top drawer.
- About an hour ago.
- Yes, I put it on.
= Hỏi Where → nơi chốn.

@f2_p2_02 p=2 d=1 t=events u=TEST
> W UK: What time does the reception begin?
? _ | listening.wh_question | wrong_wh
* At six o'clock.
- At the front desk.
- The reception area is big.
= Hỏi What time → giờ. "reception area" là bẫy lặp từ.

@f2_p2_03 p=2 d=1 t=hr u=TEST
> M AU: Who's the new marketing manager?
? _ | listening.wh_question | wrong_wh
* A woman from our Boston office.
- She manages it well.
- Next Monday.
= Hỏi Who → người.

@f2_p2_04 p=2 d=2 t=travel u=TEST
> W CA: How long is the flight to Singapore?
? _ | listening.wh_question | wrong_wh
* About six hours.
- Twice a week.
- From gate twelve.
= How long → khoảng thời gian.

@f2_p2_05 p=2 d=2 t=retail u=TEST
> M UK: Do you have this shirt in a larger size?
? _ | listening.yes_no |
* Let me check in the back.
- It's a large store.
- I paid in cash.
= Trả lời gián tiếp: để tôi kiểm tra kho.

@f2_p2_06 p=2 d=2 t=office u=TEST
> W US: Why is the office so quiet today?
? _ | listening.wh_question |
* Most people are at the trade show.
- I'll turn the music down a little for you.
- Yes, it's quite large.
= Why → lý do: mọi người đi hội chợ.

@f2_p2_07 p=2 d=2 t=finance u=TEST
> M CA: Has the payment been processed?
? _ | listening.yes_no |
* It went through this morning.
- A processing plant.
- I'll pay you back tomorrow.
= "It went through" = đã được xử lý.

@f2_p2_08 p=2 d=2 t=dining u=TEST
> W AU: Should we order pizza or sandwiches for the meeting?
? _ | listening.choice |
* Sandwiches are easier to share.
- Yes, we should.
- At twelve thirty.
= Câu hỏi lựa chọn → chọn sandwiches.

@f2_p2_09 p=2 d=2 t=office u=TEST
> M US: Can you help me move these boxes?
? _ | listening.request |
* Sure, where do they go?
- The boxes are empty.
- I moved here last year.
= Đồng ý giúp.

@f2_p2_10 p=2 d=2 t=technology u=TEST
> W UK: The Wi-Fi isn't working in the conference room.
? _ | listening.statement |
* I'll restart the router.
- It's working well, thanks.
- The conference is in May.
= Nêu sự cố → đề xuất giải pháp.

@f2_p2_11 p=2 d=3 t=hr u=TEST
> M AU: When will we hear back about the job applications?
? _ | listening.wh_question |
* The hiring manager is still reviewing them.
- I applied for the position on the Web site.
- Through the back entrance.
= Trả lời gián tiếp: vẫn đang xem xét.

@f2_p2_12 p=2 d=3 t=marketing u=TEST
> W CA: Aren't you presenting the sales figures today?
? _ | listening.negative_question |
* No, that's been moved to Friday.
- Yes, it was a nice present.
- About twenty percent.
= Câu hỏi phủ định → "đã dời sang thứ Sáu".

@f2_p2_13 p=2 d=3 t=shipping u=TEST
> M UK: Which courier should we use for this package?
? _ | listening.wh_question |
* The one we used last time was fast.
- It weighs about two kilos.
- I'll pack it tonight.
= Which → chọn hãng đã dùng lần trước.

@f2_p2_14 p=2 d=3 t=office u=TEST
> W US: You're coming to the team lunch, aren't you?
? _ | listening.tag_question |
* I wouldn't miss it.
- Lunch was delicious.
- No, the team is small.
= "I wouldn't miss it" = chắc chắn sẽ đến.

@f2_p2_15 p=2 d=3 t=events u=TEST
> M CA: Why don't we hire a photographer for the event?
? _ | listening.suggestion |
* That's a good idea.
- Because it was expensive.
- I took the photo myself.
= "Why don't we…" là lời đề nghị → đồng ý.

@f2_p2_16 p=2 d=3 t=travel u=TEST
> W AU: Would you prefer a window or an aisle seat?
? _ | listening.choice |
* I don't mind either.
- Yes, please.
- It's a long flight.
= Lựa chọn → "không quan trọng" là câu trả lời hợp lệ.

@f2_p2_17 p=2 d=3 t=facilities u=TEST
> M US: Who should I call about the broken heater?
? _ | listening.wh_question |
* The building manager's number is on the wall.
- It's been far too hot in here all morning.
- Yes, it broke yesterday.
= Trả lời gián tiếp: số của quản lý tòa nhà ở trên tường.

@f2_p2_18 p=2 d=3 t=finance u=TEST
> W UK: How did the quarterly sales compare to last year?
? _ | listening.wh_question |
* They were slightly higher.
- Every three months.
- In the sales department.
= So sánh → "cao hơn một chút".

@f2_p2_19 p=2 d=4 t=office u=TEST
> M AU: I left my umbrella in the lobby.
? _ | listening.statement |
* The security desk keeps lost items.
- It might rain later.
- Yes, the lobby was redesigned last spring.
= Phản hồi hữu ích: bàn bảo vệ giữ đồ thất lạc.

@f2_p2_20 p=2 d=4 t=hr u=TEST
> W CA: Do you know when the new interns start?
? _ | listening.indirect_question |
* Ask Mr. Davis in HR.
- They're very talented.
- Yes, I know the way.
= Câu hỏi gián tiếp → chỉ người biết.

@f2_p2_21 p=2 d=4 t=retail u=TEST
> M UK: Isn't this item on sale?
? _ | listening.negative_question |
* The sale ended yesterday.
- I sold it last week.
- It's on the second shelf.
= Trả lời: đợt giảm giá đã kết thúc hôm qua.

@f2_p2_22 p=2 d=4 t=management u=TEST
> W US: The client wants the report a day early.
? _ | listening.statement |
* Then we'll need to work late tonight.
- I reported the problem to my manager yesterday.
- They usually arrive early every single day.
= Phản hồi hợp lý: phải làm thêm tối nay.

@f2_p2_23 p=2 d=4 t=technology u=TEST
> M CA: Could you show me how to use the new scanner?
? _ | listening.request |
* I'm on my way to a meeting, but Jen can.
- It scans in color.
- Yes, I showed it to the whole department.
= Từ chối khéo và giới thiệu người khác.

@f2_p2_24 p=2 d=5 t=finance u=TEST
> W AU: Why was the budget meeting cancelled?
? _ | listening.wh_question |
* Didn't you get the e-mail from Ms. Lee?
- On the fourth floor.
- It's a much larger budget than last year's.
= Trả lời bằng câu hỏi ngược (e-mail đã giải thích).

@f2_p2_25 p=2 d=5 t=office u=TEST
> M US: Where are we holding the training session?
? _ | listening.wh_question |
* It's going to be online this time.
- It's mostly about the new safety regulations.
- For two hours.
= Trả lời gián tiếp: lần này học trực tuyến.

// Part 3 — 13 conversations
@f2_p3_01 p=3 d=2 t=office u=TEST
> M US: Hi, Karen. I'm going to the post office at lunch. Do you need anything mailed?
> W CA: Actually, yes. Could you send this package to our Toronto office? It has the signed contracts.
> M US: Sure. Should I send it express?
> W CA: Yes, please. They need it by Thursday. Here's the company credit card.
? Where is the man going at lunch? | listening.detail |
* To the post office
- To a bank
- To a restaurant
- To a client's office
= "I'm going to the post office at lunch".
? What is in the package? | listening.detail |
* Contracts
- Product samples
- Business cards
- A laptop
= "It has the signed contracts".
? What does the woman give the man? | listening.detail |
* A credit card
- An address label
- Some cash
- A receipt
= "Here's the company credit card".
~ express, package

@f2_p3_02 p=3 d=2 t=retail u=TEST
> W UK: Excuse me, I'm looking for a printer that can also scan documents.
> M AU: These models on the left do both. This one is our most popular. It's wireless, so you can print from your phone.
> W UK: That sounds good. Is it on sale?
> M AU: Not this week, but if you sign up for our store card, you'll get fifteen percent off today.
? What is the woman looking for? | listening.main_idea |
* A printer
- A phone
- A scanner repair
- A store card
= Tìm máy in có chức năng quét.
? What does the man say about the popular model? | listening.detail |
* It works without cables.
- It is on sale this week.
- It is the cheapest one.
- It prints in color only.
= "It's wireless".
? How can the woman get a discount? | listening.detail |
* By signing up for a card
- By buying two items
- By ordering online
- By returning next week
= "if you sign up for our store card, you'll get fifteen percent off".
~ wireless, sign up

@f2_p3_03 p=3 d=3 t=hr u=TEST
> M CA: Amy, I heard you're moving to the London office next month. Congratulations!
> W US: Thanks! I'll be leading the new design team there. I'm excited but a little nervous.
> M CA: You'll do great. Have you found a place to live yet?
> W US: Not yet. The company is giving me a temporary apartment for the first month, so I'll look for something once I'm there.
? What will the woman do next month? | listening.detail |
* Transfer to another office
- Start a new company
- Take a vacation
- Retire from her job
= "moving to the London office next month".
? What will the woman be responsible for? | listening.detail |
* Leading a team
- Hiring designers
- Opening a store
- Training new staff
= "I'll be leading the new design team".
? What does the woman say about housing? | listening.detail |
* The company will provide it temporarily.
- She has bought an apartment.
- She will stay with a friend.
- She found a place online.
= "The company is giving me a temporary apartment for the first month".
~ temporary, transfer

@f2_p3_04 p=3 d=3 t=dining u=TEST
> W AU: Hi, I'm calling to order lunch for a meeting tomorrow. We need sandwiches for twelve people.
> M UK: No problem. We have a sandwich platter that serves twelve. Would you like drinks as well?
> W AU: Just bottled water, please. Can you deliver it by eleven forty-five?
> M UK: Our drivers start deliveries at noon. But you're welcome to pick it up earlier.
? Why is the woman calling? | listening.purpose |
* To place a food order
- To book a meeting room
- To complain about a delivery
- To ask about job openings
= Đặt bữa trưa cho cuộc họp.
? What does the woman want to drink? | listening.detail |
* Water
- Coffee
- Juice
- Tea
= "Just bottled water".
? What does the man imply when he says, "Our drivers start deliveries at noon"? | listening.implied_meaning | d=4
* The requested delivery time is not possible.
- The food will arrive early.
- The drivers are very busy today.
- There is an extra delivery charge.
= Tài xế bắt đầu giao lúc 12 giờ → không thể giao lúc 11:45.
~ platter, pick up

@f2_p3_05 p=3 d=3 t=technology u=TEST
> M US: Lisa, I can't log in to the customer database. It says my password has expired.
> W CA: That happens every ninety days. You should have received an e-mail reminder last week.
> M US: I must have missed it. How do I reset it?
> W CA: Click "Forgot password" on the login page, and a code will be sent to your phone.
? What problem does the man have? | listening.problem |
* He cannot access a database.
- His phone is broken.
- He lost a customer's file.
- His e-mail is not working.
= Không đăng nhập được vì mật khẩu hết hạn.
? According to the woman, how often do passwords expire? | listening.detail |
* Every ninety days
- Every week
- Every month
- Every year
= "every ninety days".
? What will be sent to the man's phone? | listening.detail |
* A code
- A new password
- A reminder e-mail
- A list of customers
= "a code will be sent to your phone".
~ expire, reset

@f2_p3_06 p=3 d=3 t=events u=TEST
> W1 UK: OK, let's finalize the plans for the company picnic. Jason, did you reserve the park?
> M AU: Yes, we have the large shelter at Riverside Park from eleven to four on Saturday the twentieth.
> W2 US: Great. I've ordered the food from Grill Masters. They'll bring everything at eleven thirty.
> W1 UK: Perfect. Now we just need to send the invitations. I'll do that this afternoon.
? What event are the speakers planning? | listening.main_idea |
* A company picnic
- A product launch
- A retirement party
- A sports tournament
= "the company picnic".
? What has Jason done? | listening.detail |
* Reserved a location
- Ordered some food
- Sent invitations
- Hired a band
= "we have the large shelter at Riverside Park".
? What will the first woman do this afternoon? | listening.next_action |
* Send invitations
- Visit the park
- Call the caterer
- Buy decorations
= "I'll do that this afternoon" (gửi thiệp mời).
~ shelter, finalize

@f2_p3_07 p=3 d=3 t=manufacturing u=TEST
> M CA: Rachel, the machine on Line 2 keeps stopping. We've lost almost an hour of production this morning.
> W AU: Did you call maintenance?
> M CA: Yes, but they're busy with a repair in the other building. They said they can't come until two.
> W AU: Then let's move the workers from Line 2 to the packaging area until then. We're behind on packing anyway.
? What problem does the man report? | listening.problem |
* A machine is not working properly.
- Some workers are absent.
- A shipment was lost.
- The building is too cold.
= Máy dây chuyền 2 liên tục dừng.
? Why can't maintenance come right away? | listening.reason |
* They are working on another repair.
- They are in a meeting.
- They need a new part.
- They are on a break.
= "they're busy with a repair in the other building".
? What does the woman suggest? | listening.suggestion |
* Moving workers to another task
- Stopping all production
- Hiring a new technician
- Buying a new machine
= Chuyển công nhân sang khu đóng gói.
~ maintenance, packaging

@f2_p3_08 p=3 d=3 t=health u=TEST
> W US: Good morning, Lakeside Dental. How can I help you?
> M UK: Hi, this is Jim Carter. I have an appointment at three today, but something came up at work. Could I come in tomorrow instead?
> W US: Let me see. Dr. Patel has an opening at nine A.M. tomorrow.
> M UK: That works. And could you send me a reminder by text message?
? Why is the man calling? | listening.purpose |
* To change an appointment
- To ask about prices
- To cancel his insurance
- To request a prescription
= Đổi lịch hẹn.
? When will the man see the dentist? | listening.detail |
* Tomorrow morning
- This afternoon
- Tomorrow afternoon
- Next week
= "nine A.M. tomorrow".
? What does the man request? | listening.request |
* A text reminder
- An e-mail receipt
- A different dentist
- Directions to the office
= "could you send me a reminder by text message?"
~ appointment, opening

@f2_p3_09r p=3 d=4 t=hr u=TEST
> W1 US: Rachel and I wanted to talk to you about the new employee orientation, Mr. Owens.
> M UK: Of course. Is there a problem?
> W2 AU: Not exactly, but the new hires keep telling us the first day is too long. We cover benefits, safety rules, and computer setup all in one afternoon.
> W1 US: We'd like to split it over two mornings instead.
> M UK: Hmm, the warehouse supervisors will want the new staff on the floor by the second day.
> W2 AU: We could hold the second session during their lunch break that week.
> M UK: All right. Send me a draft schedule and I'll look at it.
? What problem do the women mention? | listening.problem |
* An orientation session is too long.
- New employees are arriving late.
- A safety rule has been ignored.
- Some computers are not working.
= "the first day is too long. We cover benefits, safety rules, and computer setup all in one afternoon".
? Why does the man say, "the warehouse supervisors will want the new staff on the floor by the second day"? | listening.implied_meaning | d=5
* To express a concern about a proposal
- To announce a change in a schedule
- To praise the work of the supervisors
- To explain why he hired more staff
= Đề xuất chia buổi định hướng ra hai buổi sáng → ông lo nhân viên mới không có mặt ở kho đúng hạn.
? What does the man ask the women to send? | listening.request |
* A draft schedule
- A list of new hires
- A safety manual
- A benefits form
= "Send me a draft schedule".
~ orientation, new hire, supervisor

@f2_p3_10 p=3 d=4 t=marketing u=TEST
> W UK: Steve, the new logo designs came in from the agency this morning. Have you had a chance to look at them?
> M US: I have. I like the second one, but the color seems too dark for our Web site.
> W UK: I agree. Should we ask them to try a lighter blue?
> M US: Yes, and let's ask for a version without the company slogan, too. It might look cleaner on business cards.
? What are the speakers discussing? | listening.main_idea |
* Logo designs
- A Web site error
- A new slogan
- Business card prices
= Thảo luận mẫu logo mới.
? What concern does the man have? | listening.problem |
* A color is too dark.
- A design is too expensive.
- The agency is late.
- The slogan is too long.
= "the color seems too dark".
? What will the speakers ask the agency to do? | listening.next_action |
* Make some changes to a design
- Create a new Web site
- Print some business cards
- Reduce their fees
= Thử màu xanh nhạt hơn và bản không có khẩu hiệu.
~ agency, slogan

@f2_p3_11r p=3 d=4 t=travel u=TEST
g: Flight Departures — Gate Area C
g| Flight | Destination | Time | Status
g| CA 208 | Denver | 10:15 | On time
g| CA 314 | Chicago | 10:40 | Delayed
g| CA 519 | Boston | 11:05 | Boarding
g| CA 622 | Seattle | 11:30 | On time
> M US: Excuse me, I just got a text saying my flight has been delayed by an hour. I have a connection to catch in Chicago this afternoon.
> W UK: Let me check. Yes, unfortunately the aircraft is still at its previous airport because of the weather.
> M US: If I wait, I'll definitely miss my connection. Is there anything else you can do?
> W UK: I can put you on a later connecting flight from Chicago. I'll also give you a meal voucher you can use at any café in the terminal.
? Why is the man concerned? | listening.problem |
* He may miss a connecting flight.
- He has lost his boarding pass.
- His seat has been changed.
- His luggage is overweight.
= "If I wait, I'll definitely miss my connection".
? Look at the graphic. Which flight is the man booked on? | listening.graphic | d=4
* CA 314
- CA 208
- CA 519
- CA 622
= Chuyến bị trễ và bay tới Chicago → CA 314.
? What will the woman give the man? | listening.offer |
* A voucher for food
- A seat upgrade
- A hotel room
- A refund
= "I'll also give you a meal voucher".
~ connection, aircraft, voucher

@f2_p3_12r p=3 d=4 t=technology u=TEST
g: Laptop Models
g| Model | Screen | Battery | Weight
g| Aero 13 | 13 inches | 10 hours | 1.1 kg
g| Aero 14 | 14 inches | 14 hours | 1.3 kg
g| Vista 15 | 15 inches | 8 hours | 1.8 kg
g| Vista 16 | 16 inches | 12 hours | 2.1 kg
> W CA: Daniel, I'm ordering new laptops for the sales team. They travel a lot, so I want to choose carefully.
> M AU: Right. The main complaint I hear is that their batteries die halfway through a long flight.
> W CA: Then battery life should be our priority. Weight matters too, but none of these are really heavy.
> M AU: Agreed. Let's go with the one that lasts longest. I'll ask the IT department to set them up before the next trip.
? Who will use the laptops? | listening.detail |
* Sales staff
- IT technicians
- New interns
- Designers
= "I'm ordering new laptops for the sales team".
? Look at the graphic. Which model will the speakers most likely order? | listening.graphic | d=4
* Aero 14
- Aero 13
- Vista 15
- Vista 16
= Ưu tiên pin lâu nhất → Aero 14 (14 giờ).
? What will the man ask the IT department to do? | listening.next_action |
* Prepare the computers
- Repair some batteries
- Approve a budget
- Train the sales team
= "I'll ask the IT department to set them up".
~ battery life, priority, set up

@f2_p3_13r p=3 d=5 t=dining u=TEST
g: Catering Menu — Lunch Boxes
g| Box | Main dish | Price
g| A | Chicken sandwich | $9
g| B | Vegetable wrap | $8
g| C | Grilled salmon | $12
g| D | Beef noodle salad | $11
> M US: Hi, I'd like to order lunch boxes for a board meeting on Thursday. Twelve people.
> W UK: Sure. Do any of your guests have dietary requirements?
> M US: Yes. Several of them don't eat meat, and two can't eat fish, so I'll order the same box for everyone to keep it simple.
> W UK: That's no problem. We'll deliver them at noon. Could I have a phone number in case our driver can't find your building?
? What event is the man ordering food for? | listening.detail |
* A board meeting
- A training session
- A retirement party
- A client visit
= "lunch boxes for a board meeting on Thursday".
? Look at the graphic. Which box will the man most likely order? | listening.graphic | d=5
* Box B
- Box A
- Box C
- Box D
= Nhiều người không ăn thịt, hai người không ăn cá, đặt một loại cho tất cả → chọn hộp cuốn rau (Box B).
? What does the woman ask for? | listening.request |
* A contact number
- A delivery address
- A credit card number
- The number of guests
= "Could I have a phone number in case our driver can't find your building?"
~ dietary requirement, deliver, board meeting

// Part 4 — 10 talks
@f2_p4_01 p=4 d=2 t=retail u=TEST
> W US: Attention, shoppers. For the next thirty minutes, all winter coats in our clothing department are forty percent off. That's right, forty percent off every winter coat, including our new wool collection. The clothing department is located on the second floor, next to the escalators. Don't miss this special offer!
? Where is the announcement being made? | listening.speaker_identity |
* In a department store
- At a factory
- In a restaurant
- At an airport
= "Attention, shoppers… clothing department".
? What items are on sale? | listening.detail |
* Coats
- Shoes
- Hats
- Gloves
= "all winter coats".
? How long will the sale last? | listening.detail |
* Thirty minutes
- One hour
- All day
- One week
= "For the next thirty minutes".
~ escalator, collection

@f2_p4_02 p=4 d=2 t=office u=TEST
> M AU: Hi, Ms. Wong. This is David from Sterling Office Supplies. I'm calling to let you know that the desk chairs you ordered have arrived early. We can deliver them to your office tomorrow afternoon. Please call me back at 555-0188 to confirm that someone will be there to receive them. Thank you.
? What is the purpose of the call? | listening.purpose |
* To arrange a delivery
- To take an order
- To apologize for a delay
- To offer a discount
= Hàng đến sớm, sắp xếp giao hàng.
? What has arrived? | listening.detail |
* Furniture
- Computers
- Paper supplies
- A printer
= "the desk chairs you ordered".
? What does the speaker ask Ms. Wong to do? | listening.request |
* Confirm someone will be available
- Pay an invoice
- Pick up the items
- Order more chairs
= "confirm that someone will be there to receive them".
~ receive, confirm

@f2_p4_03r p=4 d=3 t=travel u=TEST
> M UK: Good afternoon, passengers. This is your captain speaking. We've now reached our cruising altitude, and we expect to land in Lisbon about fifteen minutes ahead of schedule. The weather there is sunny, with a temperature of twenty-four degrees. You may notice some light turbulence over the mountains in about an hour. Nothing unusual for this route. Our cabin crew will begin serving drinks and snacks shortly. Please sit back, relax, and enjoy the flight.
? Who most likely is the speaker? | listening.speaker_identity |
* A pilot
- A tour guide
- A flight attendant
- A weather reporter
= "This is your captain speaking".
? What does the speaker say about the flight? | listening.detail |
* It will arrive early.
- It is full.
- It will stop in another city.
- It left late.
= "land in Lisbon about fifteen minutes ahead of schedule".
? Why does the speaker say, "Nothing unusual for this route"? | listening.implied_meaning | d=4
* To reassure the passengers
- To explain a change in the route
- To apologize for a delay
- To describe the view from the plane
= Báo trước có nhiễu động nhẹ rồi nói "bình thường với tuyến này" → trấn an hành khách.
~ cruising altitude, turbulence, cabin crew

@f2_p4_04 p=4 d=3 t=hr u=TEST
> M US: Good morning, everyone. As you know, our company will be moving to a new building on Grant Street at the end of next month. The new office is bigger and closer to the subway station. Next week, each department will receive moving boxes. Please pack your personal items and label each box with your name and department. The moving company will handle all furniture and equipment.
? What is the talk mainly about? | listening.main_idea |
* An office relocation
- A new subway line
- A company merger
- A furniture sale
= Công ty chuyển văn phòng.
? What is mentioned about the new building? | listening.detail |
* It is near public transportation.
- It has a cafeteria.
- It is downtown.
- It is smaller than the current one.
= "closer to the subway station".
? What are employees asked to do? | listening.request |
* Label their boxes
- Move their own furniture
- Visit the new office
- Order new equipment
= "label each box with your name and department".
~ relocation, label

@f2_p4_05r p=4 d=3 t=marketing u=TEST
> W CA: Thanks for coming, everyone. As you know, our new energy drink goes on sale in three weeks. The focus group results came in yesterday, and people loved the taste. The name, on the other hand... well, let's just say it didn't make the same impression. Several people said it sounded like a cleaning product. So, we need new ideas by Friday. Please work in your teams this afternoon, and each team should suggest three names. I'll share the focus group report with you now.
? What product is being discussed? | listening.detail |
* A drink
- A cleaning product
- A snack bar
- A sports shoe
= "our new energy drink goes on sale in three weeks".
? What does the speaker imply when she says, "let's just say it didn't make the same impression"? | listening.implied_meaning | d=5
* People did not like the product name.
- The product tasted bad.
- The focus group was too small.
- The launch date must change.
= Vị được khen, còn cái tên thì không → người tham gia không thích tên sản phẩm.
? What are the listeners asked to do? | listening.request |
* Suggest new names
- Test a product
- Organize a focus group
- Design a package
= "each team should suggest three names".
~ focus group, impression, go on sale

@f2_p4_06 p=4 d=3 t=media u=TEST
> M UK: Good evening. This is the Metro Traffic Report. Drivers on Highway 9 should expect heavy delays this evening due to road construction near the Elm Street exit. Two lanes are closed, and traffic is moving slowly. We recommend using Route 15 as an alternative. The construction is expected to continue until Friday.
? What is causing delays? | listening.reason |
* Road work
- An accident
- Bad weather
- A sports event
= "due to road construction".
? What does the speaker recommend? | listening.suggestion |
* Taking a different road
- Leaving work early
- Using public transportation
- Driving slowly
= "using Route 15 as an alternative".
? When will the construction end? | listening.detail |
* On Friday
- Tonight
- Next week
- On Monday
= "expected to continue until Friday".
~ lane, alternative

@f2_p4_07 p=4 d=4 t=events u=TEST
> W AU: Thank you all for coming to tonight's awards ceremony. Before we present the first award, I'd like to thank our sponsor, Brightway Bank, for their generous support. I'd also like to remind everyone that the photographer will be taking group photos in the lobby after the ceremony. Now, the first award of the evening goes to... well, let's see who it is after this short video.
? Where is the talk taking place? | listening.speaker_identity |
* At an awards ceremony
- At a bank
- At a photography class
- At a job fair
= "tonight's awards ceremony".
? Who does the speaker thank? | listening.detail |
* A sponsor
- A photographer
- The audience members
- A video producer
= "thank our sponsor, Brightway Bank".
? What will happen after the ceremony? | listening.detail |
* Photos will be taken.
- A video will be shown.
- Dinner will be served.
- Awards will be mailed.
= "taking group photos in the lobby after the ceremony".
~ sponsor, generous

@f2_p4_08r p=4 d=4 t=office u=TEST
> M AU: Hi, Grace, it's Paul from the facilities office. I'm calling about the request you sent this morning for a larger meeting room on Thursday. Room 6B is available, and it seats thirty. You mentioned you'd be showing a video. That room has the new projector we installed last month. I've booked it for you from two to five. If you need anything else, like extra chairs or refreshments, just reply to my e-mail and I'll take care of it.
? Why is the speaker calling? | listening.purpose |
* To respond to a room request
- To report a broken projector
- To invite Grace to a meeting
- To order refreshments
= "calling about the request you sent this morning for a larger meeting room".
? Why does the speaker say, "That room has the new projector we installed last month"? | listening.implied_meaning | d=5
* To show that the room suits the listener's needs
- To ask the listener to test some equipment
- To explain why the room is expensive
- To apologize for a technical problem
= Grace sẽ chiếu video → phòng 6B có máy chiếu mới, phù hợp nhu cầu.
? How can the listener request extra items? | listening.detail |
* By replying to an e-mail
- By calling the front desk
- By filling out a form
- By visiting the facilities office
= "just reply to my e-mail and I'll take care of it".
~ facilities, seat, refreshments

@f2_p4_09r p=4 d=4 t=technology u=TEST
g: Phone Repair Prices
g| Repair | Price
g| Screen replacement | $120
g| Battery replacement | $60
g| Charging port repair | $45
g| Camera repair | $85
> W UK: Thank you for calling Quickfix Phone Repair. Our shop is open Monday to Saturday, nine to seven. We repair all major phone brands, and most repairs take less than an hour. This month, we're offering a special deal. If your phone won't hold a charge for a full day, we'll replace the part at half our regular price. To book a repair, press one. To check the status of a repair, press two.
? What is the purpose of the message? | listening.purpose |
* To give information about a business
- To confirm a repair booking
- To advertise a new phone
- To announce a change in hours
= Lời chào tự động của tiệm sửa điện thoại: giờ mở cửa, dịch vụ, ưu đãi.
? Look at the graphic. How much does the special deal cost this month? | listening.graphic | d=4
* $30
- $60
- $45
- $120
= Điện thoại không giữ pin cả ngày → thay pin ($60) được giảm một nửa → $30.
? According to the message, why should a listener press two? | listening.detail |
* To check on a repair
- To book a repair
- To speak to a manager
- To hear the shop's address
= "To check the status of a repair, press two".
~ hold a charge, regular price, status

@f2_p4_10r p=4 d=5 t=management u=TEST
g: Customer Satisfaction Scores
g| Branch | Score (out of 10)
g| Northgate | 8.6
g| Lakeview | 7.1
g| Hillcrest | 9.2
g| Bayside | 6.4
> M US: Let's look at this year's customer satisfaction scores. I'm very pleased with our branch on the hill. It has the highest score again. The branch with the lowest score opened only six months ago, and its staff are still new, so I'm not too worried. But Lakeview has dropped two points since last year, and that does concern me. I'd like the Lakeview manager to visit Hillcrest next month to learn how their team handles customers.
? What is the speaker mainly discussing? | listening.main_idea |
* Customer survey results
- A new branch opening
- Staff training costs
- A change in management
= "this year's customer satisfaction scores".
? Look at the graphic. Which branch opened six months ago? | listening.graphic | d=5
* Bayside
- Northgate
- Lakeview
- Hillcrest
= Chi nhánh điểm thấp nhất mở cách đây 6 tháng → Bayside (6.4).
? What does the speaker want the Lakeview manager to do? | listening.request |
* Visit another branch
- Hire more staff
- Conduct a survey
- Lower prices
= "visit Hillcrest next month to learn how their team handles customers".
~ satisfaction, branch, concern
