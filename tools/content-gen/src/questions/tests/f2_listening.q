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

@f2_p3_09 p=3 d=4 t=travel u=TEST
g: Flights to Chicago — Friday
g| Flight | Departs | Price
g| BA 210 | 7:00 A.M. | $320
g| BA 214 | 10:30 A.M. | $280
g| BA 218 | 1:15 P.M. | $250
g| BA 222 | 6:45 P.M. | $210
> M AU: I need to book a flight to Chicago for Friday. The client meeting there starts at five P.M.
> W CA: The flight takes about two and a half hours. Do you want the cheapest option?
> M AU: Normally, yes, but the cheapest one leaves too late. I'd like the least expensive flight that still gets me there before the meeting with time to spare.
> W CA: OK. I'll book it now and send you the confirmation.
? Why is the man traveling to Chicago? | listening.purpose |
* To meet a client
- To attend a conference
- To visit family
- To interview for a job
= "The client meeting there starts at five P.M."
? Look at the graphic. Which flight will the man most likely take? | listening.graphic | d=5
* BA 218
- BA 210
- BA 214
- BA 222
= Chuyến rẻ nhất (6:45 P.M.) quá muộn; rẻ kế tiếp là BA 218 (1:15 P.M., đến khoảng 3:45) → kịp họp lúc 5 giờ.
? What will the woman send the man? | listening.next_action |
* A booking confirmation
- A meeting agenda
- A hotel list
- A taxi receipt
= "send you the confirmation".
~ confirmation, time to spare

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

@f2_p3_11 p=3 d=4 t=finance u=TEST
> M CA: Hi, I'm calling about a charge on my credit card statement. There's a payment of ninety dollars to Westfield Electronics, but I didn't buy anything there.
> W AU: I'm sorry to hear that. I can see the charge. Was your card ever lost or stolen?
> M CA: No, it's been in my wallet the whole time.
> W AU: Then someone may have copied your card details. I'll cancel this card right away and send you a new one. You won't be responsible for the charge.
? Why is the man calling? | listening.purpose |
* To report an unfamiliar charge
- To pay a bill
- To order electronics
- To increase his credit limit
= Có khoản thanh toán anh không thực hiện.
? What does the man say about his card? | listening.detail |
* It has not left his possession.
- It was stolen last week.
- It expired recently.
- He gave it to a friend.
= "it's been in my wallet the whole time".
? What does the woman say she will do? | listening.next_action |
* Issue a replacement card
- Call the electronics store
- Increase his payment
- Close his bank account
= Hủy thẻ và gửi thẻ mới.
~ statement, charge

@f2_p3_12 p=3 d=4 t=housing u=TEST
> W US: Hi, I'm calling from apartment 4B. The kitchen sink has been leaking since last night.
> M CA: I'm sorry about that. Our plumber is fixing a pipe in another building right now.
> W US: The water is starting to reach the floor. I put a bucket under it, though.
> M CA: OK, please turn off the water valve under the sink. I'll send the plumber to you as soon as he's done.
? What problem does the woman report? | listening.problem |
* A sink is leaking.
- A window is broken.
- The heating is off.
- A door won't lock.
= "The kitchen sink has been leaking".
? Who most likely is the man? | listening.speaker_identity |
* A building manager
- A plumber
- A neighbor
- A real estate agent
= Anh điều phối thợ sửa ống nước cho các tòa nhà → quản lý tòa nhà.
? What does the man ask the woman to do? | listening.request |
* Turn off the water supply
- Call a plumber herself
- Buy a new bucket
- Leave the apartment
= "turn off the water valve under the sink".
~ leak, valve

@f2_p3_13 p=3 d=5 t=management u=TEST
> M UK: Olivia, our customer service team received almost twice as many calls last month as usual.
> W AU: That's because of the new billing system. Many customers were confused by the new invoice format.
> M UK: Maybe we should create a short video explaining the new invoices.
> W AU: Good idea. Actually, our marketing intern is very good at video editing. I'll ask if she can help.
? What does the man say about last month? | listening.detail |
* There were more calls than normal.
- Sales decreased.
- Several staff members left.
- A new office opened.
= "almost twice as many calls last month as usual".
? What caused the problem? | listening.reason |
* A change in invoice format
- A shortage of staff
- A broken phone system
- An increase in prices
= Khách bối rối vì mẫu hóa đơn mới.
? Why does the woman mention the marketing intern? | listening.implied_meaning | d=5
* The intern could help make a video.
- The intern designed the invoices.
- The intern answered customer calls.
- The intern will be hired full-time.
= Thực tập sinh giỏi dựng video → có thể giúp làm video hướng dẫn.
~ invoice, billing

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

@f2_p4_03 p=4 d=3 t=travel u=TEST
> W UK: Good afternoon, passengers. This is your captain speaking. We are currently flying at thirty-five thousand feet, and we expect to land in Madrid about fifteen minutes ahead of schedule. The weather in Madrid is sunny with a temperature of twenty-four degrees. Our flight attendants will be coming through the cabin shortly to collect any trash.
? Who is the speaker? | listening.speaker_identity |
* A pilot
- A flight attendant
- A tour guide
- A weather reporter
= "This is your captain speaking".
? What does the speaker say about the flight? | listening.detail |
* It will arrive early.
- It has been delayed.
- It will make a stop.
- It is very crowded.
= "about fifteen minutes ahead of schedule".
? What will the flight attendants do soon? | listening.next_action |
* Collect garbage
- Serve meals
- Sell duty-free items
- Hand out forms
= "collect any trash".
~ ahead of schedule, cabin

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

@f2_p4_05 p=4 d=3 t=marketing u=TEST
> W CA: Are you tired of spending hours cleaning your home? Try SparkleBot, the robot vacuum that cleans your floors while you relax. SparkleBot works on carpets and hard floors, and you can control it with your smartphone. Order this week on our Web site and receive a free set of replacement brushes. SparkleBot — let the robot do the work!
? What is being advertised? | listening.main_idea |
* A cleaning device
- A cleaning service
- A smartphone
- A carpet store
= Robot hút bụi.
? What feature of the product is mentioned? | listening.detail |
* It can be operated by phone.
- It is very quiet.
- It has a long battery life.
- It comes in several colors.
= "you can control it with your smartphone".
? What will customers receive if they order this week? | listening.detail |
* Extra parts
- Free shipping
- A discount
- A second robot
= "a free set of replacement brushes".
~ vacuum, replacement

@f2_p4_06 p=4 d=3 t=news u=TEST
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

@f2_p4_08 p=4 d=4 t=office u=TEST
g: Conference Room Bookings — Tuesday
g| Room | Floor | Capacity
g| Room A | 2 | 6
g| Room B | 2 | 12
g| Room C | 3 | 20
g| Room D | 5 | 40
> M CA: Hi, Jenny, it's Paul. I'm organizing the training session for the new sales staff on Tuesday. There will be fifteen people, including me. I wanted to book a room on the second floor, but neither of those rooms is big enough. Could you please reserve the smallest room that will fit all of us? Thanks.
? Why is the speaker calling? | listening.purpose |
* To reserve a room
- To cancel a training session
- To hire sales staff
- To ask for directions
= Đặt phòng cho buổi đào tạo.
? How many people will attend the session? | listening.detail |
* Fifteen
- Twelve
- Twenty
- Forty
= "fifteen people, including me".
? Look at the graphic. Which room will most likely be booked? | listening.graphic | d=5
* Room C
- Room A
- Room B
- Room D
= 15 người; phòng nhỏ nhất đủ chỗ là Room C (20 người).
~ capacity, organize

@f2_p4_09 p=4 d=4 t=technology u=TEST
> W US: Welcome to today's webinar on online security for small businesses. My name is Hannah Lee, and I've worked in cybersecurity for over ten years. Today, I'll explain three simple steps you can take to protect your company's data. At the end of the webinar, there will be time for questions, so please type them in the chat box at any time. A recording of today's session will be e-mailed to all participants.
? What is the topic of the webinar? | listening.main_idea |
* Protecting business data
- Starting a small business
- Online marketing
- Hiring IT staff
= "online security for small businesses".
? How can listeners ask questions? | listening.detail |
* By typing them in a chat box
- By calling a phone number
- By sending an e-mail
- By raising their hands
= "please type them in the chat box".
? What will participants receive? | listening.detail |
* A recording of the session
- A certificate
- A software discount
- A printed guide
= "A recording of today's session will be e-mailed".
~ webinar, cybersecurity

@f2_p4_10 p=4 d=5 t=management u=TEST
> M AU: Hi, Grace. It's Leo. I've looked over the proposal for the new customer loyalty program. Overall, I think it's excellent. But the budget seems a little high. You've included the cost of printing membership cards, but most of our customers use our mobile app. Anyway, I'd like to discuss this with you before Thursday's meeting with the director. Could you stop by my office tomorrow morning?
? What has the speaker reviewed? | listening.detail |
* A proposal
- A budget report
- A mobile app
- A job application
= "I've looked over the proposal".
? What does the speaker imply when he says, "most of our customers use our mobile app"? | listening.implied_meaning | d=5
* The printing cost may be unnecessary.
- The app should be redesigned.
- Customers prefer printed cards.
- The program should be cancelled.
= Khách dùng app → chi phí in thẻ có thể không cần.
? What does the speaker ask Grace to do? | listening.request |
* Come to his office
- Call the director
- Revise the app
- Print some cards
= "Could you stop by my office tomorrow morning?"
~ loyalty program, proposal
