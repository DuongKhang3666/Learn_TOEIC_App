// Full test 8 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f8_p1_01 p=1 d=1 t=office u=TEST img=f8_p1_01.jpg
img: An open laptop and a desktop computer are on a white desk beside a window. A small plant is on the windowsill.
? _ | listening.photo_state | person_absent
* A laptop is open on a desk.
- A woman is plugging in a laptop.
- A window is being opened.
- Some plants are being watered.
= Không có người → loại câu hành động. Laptop đang mở trên bàn.
~ windowsill, desktop computer

@f8_p1_02 p=1 d=1 t=outdoors u=TEST img=f8_p1_02.jpg
img: A wooden bridge with railings crosses over a small stream in a forest. No people are on the bridge.
? _ | listening.photo_state | person_absent
* A bridge crosses over a stream.
- Some people are fishing in a stream.
- A bridge is being built.
- Some hikers are crossing a bridge.
= Không có người. Cây cầu bắc qua dòng suối.
~ stream, railing

@f8_p1_03 p=1 d=2 t=dining u=TEST img=f8_p1_03.jpg
img: A server in a white uniform is pouring a drink into a glass at a table by a large window. A plate of food is on the table.
? _ | listening.photo_action | related_object
* A server is pouring a beverage.
- A server is clearing some plates.
- A server is opening a window.
- A server is wiping a table.
= Người phục vụ đang rót đồ uống. Đĩa thức ăn và cửa sổ có trong ảnh nhưng cô ấy không dọn đĩa hay mở cửa sổ.
~ server, beverage

@f8_p1_04 p=1 d=2 t=construction u=TEST img=f8_p1_04.jpg
img: A tall red ladder is leaning against a white wall in an empty room. Sunlight comes through an arched window. Some tools are on the floor.
? _ | listening.photo_state | person_absent
* A ladder is leaning against a wall.
- A man is climbing a ladder.
- A window is being installed.
- A wall is being painted.
= Không có người → loại câu hành động. Thang dựa vào tường (trạng thái).
~ lean against, arched window

@f8_p1_05 p=1 d=3 t=retail u=TEST img=f8_p1_05.jpg
img: Pairs of jeans are hanging on a long rack in a store. Price tags hang from some of them. No shoppers are visible.
? _ | listening.photo_state | person_absent
* Some clothing is hanging on a rack.
- A shopper is trying on some jeans.
- Some jeans are being folded.
- A rack is being moved outside.
= Không có người → loại câu hành động. Quần jeans đang treo trên giá.
~ rack, price tag

@f8_p1_06 p=1 d=3 t=transportation u=TEST img=f8_p1_06.jpg
img: A mechanic is reaching into the open hood of a car, working on the engine. Another person's hand is also on the engine.
? _ | listening.photo_action |
* The hood of a vehicle has been opened.
- A car is being washed.
- A mechanic is changing a tire.
- A car is being driven onto a lift.
= Nắp ca-pô đang mở, thợ sửa động cơ. Không rửa xe hay thay lốp.
~ hood, engine

// Part 2 — 25 question-response items
@f8_p2_01 p=2 d=1 t=office u=TEST
> M CA: Where can I find the employee handbook?
? _ | listening.wh_question | wrong_wh
* It's on the company intranet.
- About fifty pages.
- Every new employee.
= Hỏi Where → nơi có.

@f8_p2_02 p=2 d=1 t=events u=TEST
> W US: Who's catering the awards banquet?
? _ | listening.wh_question | wrong_wh
* Golden Spoon Catering.
- Next Friday evening.
- About two hundred guests.
= Hỏi Who → công ty.

@f8_p2_03 p=2 d=1 t=transportation u=TEST
> M UK: What time does the express train arrive in Leeds?
? _ | listening.wh_question | wrong_wh
* At ten past four.
- On platform six.
- It's very fast.
= Hỏi What time → giờ.

@f8_p2_04 p=2 d=1 t=retail u=TEST
> W AU: Is this sweater available in green?
? _ | listening.yes_no |
* Only in blue and gray, sorry.
- It's very warm.
- Yes, I like green tea.
= Trả lời có/không về màu.

@f8_p2_05 p=2 d=2 t=hr u=TEST
> M AU: Why was the staff training postponed?
? _ | listening.wh_question | wrong_wh
* The trainer got sick.
- In the main hall.
- Until two o'clock.
= Hỏi Why → lý do.

@f8_p2_06 p=2 d=2 t=finance u=TEST
> W CA: How much is the annual membership fee?
? _ | listening.wh_question | wrong_wh
* Ninety dollars a year.
- Every January.
- Over five hundred members.
= Hỏi How much → giá.

@f8_p2_07 p=2 d=2 t=dining u=TEST
> M CA: Would you like soup or salad with your sandwich?
? _ | listening.choice |
* Salad, please.
- Yes, I'd like a sandwich.
- It's very fresh.
= Chọn một món.

@f8_p2_08 p=2 d=2 t=office u=TEST
> W UK: The air conditioning in Room 5 isn't working.
? _ | listening.statement |
* I'll report it to maintenance.
- It's a nice room.
- The air is fresh today.
= Phản hồi bằng giải pháp.

@f8_p2_09 p=2 d=2 t=travel u=TEST
> M UK: When does the museum close on Sundays?
? _ | listening.wh_question | wrong_wh
* At five o'clock.
- Near the river.
- Fifteen dollars.
= Hỏi When → giờ.

@f8_p2_10 p=2 d=2 t=technology u=TEST
> W US: Could you install the new antivirus program on my computer?
? _ | listening.request |
* Sure, I'll do it after lunch.
- It's a new program.
- My computer is fine.
= Đồng ý giúp.

@f8_p2_11 p=2 d=2 t=marketing u=TEST
> M AU: Which social media platform brings us the most customers?
? _ | listening.wh_question | wrong_wh
* Mostly Instagram.
- Every day at noon.
- About ten posts.
= Hỏi Which → nền tảng.

@f8_p2_12 p=2 d=3 t=office u=TEST
> W AU: Haven't you finished the presentation slides yet?
? _ | listening.negative_question |
* I just need to add a chart.
- The slide is in the park.
- He presented it well.
= Gần xong, chỉ cần thêm biểu đồ.

@f8_p2_13 p=2 d=3 t=hr u=TEST
> M CA: How many people applied for the marketing position?
? _ | listening.wh_question | wrong_wh
* Over sixty.
- Last Thursday.
- In the HR office.
= Hỏi How many → số lượng.

@f8_p2_14 p=2 d=3 t=events u=TEST
> W CA: Why don't we hold the workshop online this year?
? _ | listening.suggestion |
* That would save on travel costs.
- Because it was online.
- The workshop was helpful.
= Đồng ý, nêu lợi ích.

@f8_p2_15 p=2 d=3 t=retail u=TEST
> M UK: Who's in charge of the store's window displays?
? _ | listening.wh_question | wrong_wh
* Nicole handles those.
- They look very nice.
- Every two weeks.
= Hỏi Who → người.

@f8_p2_16 p=2 d=3 t=travel u=TEST
> W UK: The hotel offers free breakfast, doesn't it?
? _ | listening.tag_question |
* Only for members.
- It's a large hotel.
- At seven thirty.
= Trả lời có điều kiện.

@f8_p2_17 p=2 d=3 t=office u=TEST
> M AU: Should I book the meeting room for one hour or two?
? _ | listening.choice |
* Two, just to be safe.
- It's on the third floor.
- Yes, please book it.
= Chọn hai giờ.

@f8_p2_18 p=2 d=3 t=finance u=TEST
> W US: What's the interest rate on this savings account?
? _ | listening.wh_question | wrong_wh
* Two point five percent.
- At the main branch.
- I opened it last year.
= Hỏi lãi suất.

@f8_p2_19 p=2 d=3 t=office u=TEST
> M CA: Would you mind covering the front desk for an hour?
? _ | listening.request |
* No problem, go ahead.
- The desk is made of wood.
- It's covered in papers.
= Đồng ý giúp.

@f8_p2_20 p=2 d=4 t=manufacturing u=TEST
> W AU: Why is production behind schedule this week?
? _ | listening.wh_question | indirect
* We're waiting for some parts.
- In the main factory.
- About five hundred units.
= Lý do gián tiếp.

@f8_p2_21 p=2 d=4 t=office u=TEST
> M UK: The new manager starts on Monday.
? _ | listening.statement |
* Has anyone prepared her office?
- I started it yesterday.
- On Mondays and Wednesdays.
= Phản hồi bằng câu hỏi liên quan.

@f8_p2_22 p=2 d=4 t=retail u=TEST
> W CA: Didn't the store offer free gift wrapping last year?
? _ | listening.negative_question | indirect
* Only during the holiday season.
- I bought a gift for my sister.
- It was wrapped nicely.
= Đính chính có điều kiện.

@f8_p2_23 p=2 d=4 t=hr u=TEST
> M AU: When will the new vacation policy take effect?
? _ | listening.wh_question | indirect
* Management hasn't announced a date.
- Two weeks per year.
- To the beach.
= Gián tiếp: chưa thông báo.

@f8_p2_24 p=2 d=4 t=events u=TEST
> W UK: Are you giving a speech at the retirement party?
? _ | listening.yes_no | indirect
* I've been asked to say a few words.
- He retired last year.
- The party room is large.
= Gián tiếp: có, được mời phát biểu.

@f8_p2_25 p=2 d=4 t=marketing u=TEST
> M CA: Let's offer a discount to first-time customers.
? _ | listening.suggestion |
* How much of a discount?
- They're my first customers.
- I counted them twice.
= Hỏi lại chi tiết.

// Part 3 — 13 conversations
@f8_p3_01 p=3 d=3 t=office u=TEST
> W UK: Hi, Brian. Do you know why the elevator isn't working?
> M CA: The building manager said it's being inspected this morning. It should be running again by eleven.
> W UK: Oh, I have a heavy box of files to take to the fifth floor.
> M CA: I can help you carry it up the stairs if you'd like.
? What problem does the woman mention? | listening.problem | word_repeat
* She cannot use the elevator to move something heavy.
- The building manager has not arrived.
- Some files are missing from a box.
- The stairs to the fifth floor are closed.
= Thang máy đang kiểm tra, cô phải mang thùng hồ sơ lên tầng 5. B, C, D lặp từ trong hội thoại.
? According to the man, why is the elevator not working? | listening.reason |
* It is undergoing an inspection.
- It was damaged by a heavy box.
- The power is out until eleven.
- It is being replaced.
= "it's being inspected this morning".
? What does the man offer to do? | listening.offer | word_repeat
* Assist the woman with a load
- Call the building manager
- Bring the files up at eleven
- Look for a cart
= "I can help you carry it up the stairs".

@f8_p3_02 p=3 d=2 t=retail u=TEST
> M US: Excuse me, I'm looking for a phone charger for this model.
> W AU: Those are in aisle six, but I think we sold out of that one yesterday.
> M US: Oh, no. I need it today.
> W AU: Our other store on Fifth Avenue may have it. I can call them for you.
? What is the man looking for? | listening.detail |
* A phone charger
- A new phone
- A phone case
- Headphones
= Sạc điện thoại.
? What problem does the woman mention? | listening.problem |
* An item may be out of stock.
- An aisle is closed.
- A price has changed.
- A store is closing.
= Có thể đã hết hàng.
? What does the woman offer to do? | listening.offer |
* Contact another store
- Order the item online
- Give a discount
- Check the warehouse
= Gọi cửa hàng khác.

@f8_p3_03 p=3 d=2 t=travel u=TEST
> W CA: Hi, I'd like to check in for my flight to Rome.
> M UK: Certainly. May I see your passport? ... Thank you. Do you have any bags to check?
> W CA: Just one suitcase.
> M UK: All right. It's a bit over the weight limit, so there's a twenty-euro fee. Or you could move some items into your carry-on bag.
? Where does the conversation take place? | listening.location |
* At an airport
- At a hotel
- At a train station
- At a travel agency
= Làm thủ tục bay.
? What problem does the man mention? | listening.problem |
* A bag is too heavy.
- A passport has expired.
- A flight is delayed.
- A seat is unavailable.
= Vali vượt cân.
? What does the man suggest? | listening.suggestion |
* Moving some items to another bag
- Taking a later flight
- Buying a new suitcase
- Paying by credit card
= Chuyển đồ sang hành lý xách tay.

@f8_p3_04 p=3 d=4 t=hr u=TEST
> M AU: Hi, Diana. I'm putting together the list of employees for the safety training next week. Are you able to attend?
> W US: Which day is it?
> M AU: Thursday from nine to noon.
> W US: I have a client call at ten. Could I join the afternoon session instead?
> M AU: Sure. There's one from one to four. I'll add you to that one.
? What is the man doing? | listening.main_idea |
* Organizing attendance for an event
- Preparing for a client call
- Writing a safety report
- Booking a meeting room
= Lập danh sách nhân viên dự đào tạo an toàn.
? What does the woman imply when she says, "I have a client call at ten"? | listening.implied_meaning | implied_meaning
* The morning session conflicts with her schedule.
- She wants the training to start at ten.
- She will invite a client to the training.
- She cannot attend any training this week.
= Buổi sáng 9–12 trùng giờ gọi khách.
? What will the man do? | listening.next_action | rejected_option
* Sign the woman up for the afternoon
- Move the training to Friday
- Cancel the woman's client call
- Shorten the morning session
= "There's one from one to four. I'll add you to that one."

@f8_p3_05 p=3 d=3 t=dining u=TEST
> W AU: Thanks for calling Tony's Pizza. What can I get for you?
> M CA: I'd like two large pizzas for delivery, please. One pepperoni and one vegetarian.
> W AU: Sure. It's a busy night, so delivery will take about an hour.
> M CA: That's a long time. Could I pick it up instead?
> W AU: Of course. It'll be ready in twenty minutes.
? What does the man order? | listening.detail |
* Two pizzas
- A salad
- Pasta
- Drinks
= Hai pizza lớn.
? What does the woman say about delivery? | listening.detail |
* It will take a long time.
- It is free.
- It is not available.
- It costs extra.
= Khoảng một giờ.
? What will the man most likely do? | listening.next_action |
* Pick up his order
- Cancel his order
- Order from another restaurant
- Wait for delivery
= Đến lấy.

@f8_p3_06r p=3 d=3 t=technology u=TEST
> W1 CA: Are you two coming to the training session on the new design software this afternoon?
> M AU: I was planning to, but a client just moved our meeting to three o'clock.
> W2 US: I can't go either. I'm still finishing the report for the board.
> W1 CA: That's a shame. The trainer is only here today.
> M AU: Will the session be recorded?
> W1 CA: I think so. I'll ask the organizer to send you both the video link.
? What are the speakers discussing? | listening.main_idea |
* A training session
- A client presentation
- A board meeting
- A software purchase
= "the training session on the new design software this afternoon".
? Why can't the man attend? | listening.reason |
* A meeting was rescheduled.
- He is going on a business trip.
- He has a report to finish.
- He is not feeling well.
= "a client just moved our meeting to three o'clock".
? What will the first woman do? | listening.next_action |
* Ask for a recording to be shared
- Lead the training herself
- Reschedule the session
- Contact the client
= "I'll ask the organizer to send you both the video link".
~ training session, recorded, organizer

@f8_p3_07 p=3 d=4 t=finance u=TEST
> W US: Mr. Grant, I'm calling from Westside Bank. We noticed an unusual purchase on your credit card this morning — about eight hundred dollars at an electronics store in Miami.
> M AU: That wasn't me. I'm in Chicago.
> W US: I thought so. I'll block the card right away and send you a new one.
> M AU: Thank you. How long will that take?
> W US: About five business days.
? Why is the woman calling? | listening.purpose | word_repeat
* To check on a transaction that may be fraudulent
- To offer a card with a higher limit
- To confirm a purchase at an electronics store
- To ask the man to visit a branch in Miami
= Giao dịch bất thường 800 đô ở Miami.
? What can be inferred about the man? | listening.detail | inference
* He did not make the purchase.
- He recently traveled to Miami.
- He lost his credit card in Chicago.
- He works at an electronics store.
= "That wasn't me. I'm in Chicago."
? What does the woman say will take about five business days? | listening.detail | time_shift
* Receiving a replacement card
- Blocking the old card
- Refunding the payment
- Investigating the store
= Khoá thẻ "right away"; thẻ mới mất khoảng năm ngày.

@f8_p3_08r p=3 d=4 t=events u=TEST
> M1 US: Okay, the charity run is two weeks away. Hannah, how's the registration going?
> W UK: Very well. We have over four hundred runners, so we've closed online sign-ups.
> M2 CA: That's great, but we only ordered three hundred and fifty T-shirts.
> W UK: The supplier needs ten days for a new order.
> M1 US: Then we'd better call them today.
> M2 CA: I'll do it right after this meeting. I'll ask for a hundred more, just to be safe.
? What event are the speakers preparing for? | listening.main_idea |
* A charity race
- A clothing sale
- A sports award ceremony
- A fundraising dinner
= "the charity run is two weeks away".
? Why does the woman say, "The supplier needs ten days for a new order"? | listening.implied_meaning | d=5
* To stress that an order must be placed soon
- To complain about a supplier
- To suggest canceling the order
- To explain why sign-ups were closed
= Còn hai tuần, nhà cung cấp cần mười ngày → phải đặt thêm áo ngay.
? What will one of the men do after the meeting? | listening.next_action |
* Order more shirts
- Reopen online registration
- Design a new logo
- Contact the runners
= "I'll do it right after this meeting. I'll ask for a hundred more".
~ charity run, registration, supplier

@f8_p3_09 p=3 d=4 t=manufacturing u=TEST
> M CA: Rita, our supplier just told me that the price of aluminum will go up ten percent next month.
> W AU: That will affect our production costs. Can we find another supplier?
> M CA: I've already contacted two others. Both are more expensive.
> W AU: Then maybe we should buy extra aluminum now, before the price increase.
> M CA: Good idea. I'll check how much storage space we have.
? What problem are the speakers discussing? | listening.problem |
* A price increase for materials
- A delayed delivery
- A broken machine
- A shortage of workers
= Giá nhôm tăng.
? What does the man say about other suppliers? | listening.detail |
* They charge more.
- They are located far away.
- They are unreliable.
- They do not sell aluminum.
= Đắt hơn.
? What will the man do next? | listening.next_action |
* Check storage capacity
- Sign a new contract
- Call the supplier
- Raise prices
= Kiểm tra kho.

@f8_p3_10 p=3 d=4 t=office u=TEST
> W CA: Thanks for meeting with me, Tom and Eric. Our client wants changes to the logo design by Wednesday.
> M UK: What kind of changes?
> W CA: They'd like a brighter color and a simpler font.
> M AU: I can work on the font today. Tom, could you try some new colors?
> M UK: Sure. I'll send you a few options this afternoon.
? What has the client requested? | listening.request | word_repeat
* Revisions to a design by midweek
- A meeting with Tom and Eric on Wednesday
- A new logo for its Web site
- Some samples printed this afternoon
= Sửa logo trước thứ Tư.
? What is NOT one of the client's requests? | listening.detail | not_mentioned
* A larger size
- A brighter color
- A simpler font
- A finished design by Wednesday
= Khách muốn màu sáng hơn, phông đơn giản, trước thứ Tư.
? What will Tom do this afternoon? | listening.next_action | wrong_speaker
* Share some color choices
- Work on the font
- Call the client
- Print the new logo
= Eric (M AU) làm phông; Tom (M UK) gửi các lựa chọn màu.

@f8_p3_11 p=3 d=4 t=transportation u=TEST
g: Bus Route 15 — Weekday Schedule
g| Stop | Departure
g| City Hall | 7:30
g| Main Library | 7:45
g| Central Hospital | 8:00
g| University | 8:20
> M AU: Excuse me, does this bus stop at the hospital?
> W UK: Yes, it does. I take it every day.
> M AU: Great. I have an appointment at eight fifteen. Will I get there in time?
> W UK: Yes, but there's construction near the library this week, so the bus usually runs about ten minutes late after that stop.
? Why is the man going to the hospital? | listening.purpose |
* He has an appointment.
- He works there.
- He is visiting a friend.
- He is delivering something.
= Có hẹn lúc 8:15.
? Look at the graphic. What time will the bus most likely reach the hospital? | listening.graphic | d=4
* 8:10
- 7:45
- 8:00
- 8:20
= Trễ khoảng 10 phút sau thư viện → 8:10.
? What does the woman say about this week? | listening.detail |
* There is construction.
- The bus fare increased.
- The route has changed.
- The bus is less crowded.
= Có công trình gần thư viện.

@f8_p3_12r p=3 d=4 t=media u=TEST
g: Magazine Advertising Prices
g| Ad size | Black and white | Color
g| Quarter page | $400 | $650
g| Half page | $700 | $1,100
g| Full page | $1,300 | $2,000
g| Back cover | — | $3,500
> M CA: Hi, I'm interested in placing an ad for my bakery in your next issue.
> W US: Wonderful. Do you know what size you'd like?
> M CA: Half a page should be enough. And it has to be in color, because the photos of our cakes are the main attraction.
> W US: No problem. The deadline for the next issue is this Friday, so please send us your design by then.
? Who most likely is the man? | listening.speaker_identity |
* A bakery owner
- A photographer
- A magazine editor
- A graphic designer
= "an ad for my bakery".
? Look at the graphic. How much will the man pay? | listening.graphic | d=4
* $1,100
- $650
- $700
- $2,000
= Nửa trang, in màu → $1,100.
? What does the woman remind the man about? | listening.detail |
* A deadline
- A payment method
- A discount
- A photo size
= "The deadline for the next issue is this Friday".
~ issue, deadline, attraction

@f8_p3_13r p=3 d=5 t=retail u=TEST
g: Return Policy
g| Item type | Return period
g| Clothing | 30 days
g| Electronics | 14 days
g| Furniture | 7 days
g| Sale items | No returns
> W AU: Hi, I'd like to return these headphones. I bought them two weeks ago, but the sound cuts out.
> M US: Let me see the receipt. Hmm, you bought them exactly fourteen days ago, so you're just in time.
> W AU: That's a relief. I was worried they were a sale item.
> M US: No, they were full price. Would you like a replacement or a refund?
> W AU: A replacement, please. I really like this brand.
? What is wrong with the headphones? | listening.problem |
* The sound stops at times.
- They are too small.
- They were damaged in delivery.
- The battery does not charge.
= "the sound cuts out".
? Look at the graphic. Which return period applies to the woman's purchase? | listening.graphic | d=5
* 14 days
- 30 days
- 7 days
- No returns
= Tai nghe là đồ điện tử, không phải hàng giảm giá → 14 ngày.
? What does the woman choose? | listening.detail |
* A replacement
- A refund
- Store credit
- A repair
= "A replacement, please".
~ return period, replacement, cut out

// Part 4 — 10 talks
@f8_p4_01 p=4 d=2 t=transportation u=TEST
> M UK: Attention, passengers on the 6:40 train to Edinburgh. Due to a signal failure, this train will be delayed by approximately thirty minutes. We apologize for the inconvenience. Complimentary coffee and tea are available at the café in the main hall for all affected passengers. Please show your ticket to the staff.
? What is the problem? | listening.problem |
* A train is delayed.
- A train is canceled.
- A platform has changed.
- A ticket machine is broken.
= Tàu trễ 30 phút.
? What caused the problem? | listening.reason |
* A signal failure
- Bad weather
- A staff shortage
- An accident
= Hỏng tín hiệu.
? What are affected passengers offered? | listening.offer |
* Free drinks
- A refund
- A bus ticket
- A meal voucher
= Cà phê và trà miễn phí.

@f8_p4_02 p=4 d=3 t=retail u=TEST
> W US: Hello, this message is for Ms. Clark. This is Ben from Sunrise Optical. Your new glasses are ready to be picked up. Our store is open from ten to seven on weekdays and until five on Saturdays. Please bring your receipt when you come. If you have any questions, call us at 555-0156.
? Why is the speaker calling? | listening.purpose |
* To let a customer know an item can be collected
- To remind a customer about an eye exam
- To report that an order was delayed
- To ask a customer to call back about a payment
= Kính mới sẵn sàng để lấy.
? What does the speaker say about the store's Saturday hours? | listening.detail | word_repeat
* It closes at five.
- It opens at ten.
- It is closed all day.
- It closes at seven.
= "until five on Saturdays". D lặp giờ đóng cửa ngày thường.
? What should Ms. Clark bring? | listening.request |
* Proof of purchase
- Her old glasses
- A form of identification
- Her eye prescription
= Biên lai.

@f8_p4_03 p=4 d=3 t=events u=TEST
> M CA: Good evening, everyone, and welcome to the opening of our new art exhibit, "Colors of the Coast." This collection features over forty paintings by local artists, all inspired by our beautiful coastline. Many of the artists are here tonight, so please feel free to talk with them. All paintings are for sale, and part of the proceeds will support our art education program.
? What is the event? | listening.main_idea |
* An art exhibit opening
- A beach cleanup
- An art class
- An auction
= Khai mạc triển lãm.
? What are listeners encouraged to do? | listening.request |
* Speak with the artists
- Paint a picture
- Make a donation
- Take photos
= Trò chuyện với họa sĩ.
? What will some of the money from sales support? | listening.detail |
* An education program
- A new museum
- Beach conservation
- The artists' travel
= Chương trình giáo dục nghệ thuật.

@f8_p4_04 p=4 d=3 t=office u=TEST
> W AU: Good morning, everyone. I'd like to remind you that our office will be closed next Monday for the national holiday. If you have any urgent deadlines, please complete your work by Friday. Also, the IT team will use the long weekend to upgrade our servers, so you won't be able to access your e-mail remotely from Saturday to Monday.
? What is the main topic of the announcement? | listening.main_idea |
* An office closure
- A new deadline policy
- A staff party
- A training session
= Văn phòng đóng cửa.
? What will the IT team do? | listening.detail |
* Upgrade servers
- Install new computers
- Change passwords
- Repair printers
= Nâng cấp máy chủ.
? What will listeners be unable to do from Saturday to Monday? | listening.detail |
* Access e-mail from outside the office
- Enter the building
- Use their phones
- Print documents
= Không truy cập e-mail từ xa.

@f8_p4_05 p=4 d=4 t=media u=TEST
> M US: This is Morning Business Report. Today's top story: Greenfield Motors has announced plans to build its first electric vehicle factory in our state. The factory will create about two thousand jobs over the next three years. Construction will begin in the spring. Later in the program, we'll speak with the governor about what this means for the local economy.
? What is the news story mainly about? | listening.main_idea |
* A company's plan to manufacture in the state
- The governor's plan for new roads
- The opening of an electric car dealership
- A decline in the local economy
= Greenfield Motors xây nhà máy xe điện đầu tiên ở bang.
? According to the speaker, what will happen over the next three years? | listening.detail | time_shift
* Thousands of people will be hired.
- Construction will be completed.
- The governor will visit the factory.
- New car models will be sold.
= Khoảng 2.000 việc làm trong ba năm. B: xây dựng mới bắt đầu mùa xuân.
? What will happen later in the program? | listening.next_action |
* A state leader will discuss the news.
- A traffic report will be given.
- A car will be reviewed.
- Listeners will share their opinions.
= Nói chuyện với thống đốc.

@f8_p4_06 p=4 d=3 t=hr u=TEST
> W CA: Hi, Mr. Lopez. This is Sandra from Bright Staffing Agency. I'm calling about the temporary receptionist position you asked us to fill. I've found two excellent candidates who can start next week. I'd like to send you their résumés today. Could you let me know which e-mail address I should use?
? Who most likely is the speaker? | listening.speaker |
* A recruitment agent
- A receptionist
- A job applicant
- A company manager
= Nhân viên công ty tuyển dụng.
? What position is being discussed? | listening.detail |
* Receptionist
- Office manager
- Sales assistant
- Accountant
= Lễ tân tạm thời.
? What does the speaker ask for? | listening.request |
* An e-mail address
- A job description
- A salary range
- An interview time
= Địa chỉ e-mail.

@f8_p4_07 p=4 d=4 t=retail u=TEST
g: Customer Satisfaction Survey
g| Category | Score (out of 10)
g| Product quality | 9.1
g| Prices | 7.4
g| Staff helpfulness | 8.6
g| Checkout speed | 5.8
> M AU: Good morning, team. I've got the results of our latest customer survey. Overall, customers are happy, especially with the quality of our products. But one area scored much lower than the others, and we need to improve it. Starting next week, we'll open two additional registers during busy hours. I'd also like each of you to suggest other ideas by Friday.
? Look at the graphic. Which area does the speaker want to improve? | listening.graphic | d=4
* Checkout speed
- Product quality
- Prices
- Staff helpfulness
= Điểm thấp nhất 5.8.
? What will happen next week? | listening.detail |
* More registers will be opened.
- Prices will be lowered.
- New staff will be hired.
- A new product will be launched.
= Mở thêm hai quầy.
? What are the listeners asked to do? | listening.request |
* Suggest ideas
- Complete a survey
- Work extra hours
- Attend a training
= Đề xuất ý tưởng.

@f8_p4_08 p=4 d=4 t=construction u=TEST
> W UK: Good morning, residents of Oak Street. This is a message from the city's public works department. Starting Monday, we will be replacing the water pipes under your street. The work is expected to take three weeks. During this time, street parking will not be allowed between eight A.M. and five P.M. Water service may be interrupted for short periods, and we will notify you at least one day in advance.
? Who most likely is the speaker? | listening.speaker_identity |
* A city employee
- A plumber hired by residents
- A parking officer
- A local business owner
= "a message from the city's public works department".
? What will residents be unable to do during the day? | listening.detail | word_repeat
* Park on the street
- Use water at all
- Leave their homes
- Drive on Oak Street
= Không được đỗ xe trên phố 8 giờ–5 giờ. B quá mức: nước chỉ bị ngắt ngắn.
? What does the speaker promise to do? | listening.detail |
* Warn residents before the water is shut off
- Provide parking in another area
- Finish the work in two weeks
- Pay for bottled water
= Báo trước ít nhất một ngày.

@f8_p4_09 p=4 d=4 t=finance u=TEST
> M CA: Welcome to today's seminar on starting a small business. Many new business owners make the mistake of not keeping enough cash for unexpected expenses. I recommend saving at least six months of operating costs before you open. In the next part of the seminar, my colleague, Rachel Kim, will explain how to apply for a small business loan.
? Who most likely are the listeners? | listening.audience |
* People planning to start businesses
- Bank employees
- Accountants
- University professors
= Người muốn mở doanh nghiệp nhỏ.
? What does the speaker recommend? | listening.suggestion |
* Saving money in advance
- Hiring an accountant
- Borrowing from family
- Starting online
= Tiết kiệm sáu tháng chi phí.
? What will Rachel Kim talk about? | listening.next_action |
* Applying for a loan
- Marketing a business
- Hiring employees
- Choosing a location
= Cách vay vốn.

@f8_p4_10 p=4 d=4 t=office u=TEST
g: Office Floor Plan
g| Floor | Department
g| 2 | Human Resources
g| 3 | Accounting
g| 4 | Marketing
g| 5 | Sales
> W US: Welcome to your first day at Parker Industries. I'll be giving you a short tour of our building. We'll start here on the second floor with human resources, where you'll pick up your ID badges. Then we'll go directly to the floor where the marketing team works, since that's where all of you will be based. We'll finish with lunch in the cafeteria on the ground floor.
? What will the listeners receive on the second floor? | listening.detail |
* ID badges
- Laptops
- Uniforms
- Lunch tickets
= Thẻ nhân viên.
? Look at the graphic. Which floor will the group visit after the second floor? | listening.graphic | d=4
* Floor 4
- Floor 3
- Floor 5
- Ground floor
= Phòng marketing ở tầng 4.
? Where will the tour end? | listening.detail |
* In the cafeteria
- In the marketing office
- In the lobby
- In a meeting room
= Ăn trưa ở căng tin.
