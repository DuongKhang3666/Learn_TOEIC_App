// Part 6 — text completion (set F). Passage lines must not start with a directive character (use • for bullets).
@p6_f_001 p=6 d=3 t=office
# email | To: Sales Team | From: Mark Hill | Subject: Quarterly meeting
Hi everyone,

Our quarterly sales meeting will take place on Thursday, July 10, at 9 A.M. in Conference Room B. Please [[1]] your sales figures for the past three months.

[[2]] We will also discuss our goals for the next quarter. Each team leader will have ten minutes to [[3]] their plans.

Coffee and pastries will be provided. If you cannot attend, please let me know [[4]] Tuesday.

Mark
tr: Chào mọi người,
tr: Cuộc họp doanh số quý sẽ diễn ra thứ Năm 10/7, 9:00 tại phòng họp B. Vui lòng mang theo số liệu bán hàng ba tháng qua.
tr: Ngoài ra, chúng ta sẽ có báo cáo từ phòng marketing. Chúng ta cũng thảo luận mục tiêu quý tới. Mỗi trưởng nhóm có mười phút trình bày kế hoạch.
tr: Có cà phê và bánh ngọt. Nếu không dự được, vui lòng báo tôi trước thứ Ba.
? _ | vocab.verb |
* bring
- borrow
- remove
- forget
= "mang theo số liệu".
? _ | reading.sentence_insertion | d=4
* The marketing department will also give an update.
- The conference room was painted last month and has new chairs.
- Our company's annual picnic is scheduled for the end of August.
- Please return your laptops to the IT department before you leave.
= Thêm nội dung họp, khớp "also" sau.
? _ | vocab.verb |
* present
- receive
- collect
- deliver
= "trình bày kế hoạch".
? _ | grammar.preposition |
* by
- until
- since
- during
= "trước/không muộn hơn thứ Ba" → by.
~ quarterly, figures

@p6_f_002 p=6 d=3 t=retail
# notice | Store Policy Update
Store Policy Update — Pine Electronics

Beginning March 1, customers will have 45 days, [[1]] of 30, to return most items. Items must be returned with a receipt and in their original packaging.

[[2]] Opened software, video games, and headphones cannot be returned for hygiene and copyright reasons.

We hope this longer return period makes shopping with us even more [[3]]. Thank you for being a [[4]] customer.
tr: Cập nhật chính sách — Pine Electronics
tr: Từ 1/3, khách có 45 ngày thay vì 30 ngày để trả phần lớn sản phẩm. Phải có biên lai và bao bì gốc.
tr: Tuy nhiên có một số ngoại lệ. Phần mềm đã mở, trò chơi điện tử và tai nghe không được trả vì lý do vệ sinh và bản quyền.
tr: Chúng tôi mong thời hạn dài hơn giúp mua sắm thuận tiện hơn. Cảm ơn quý khách trung thành.
? _ | grammar.prep_conj |
* instead
- because
- regardless
- ahead
= "instead of" = thay vì.
? _ | reading.sentence_insertion | d=4
* However, there are some exceptions.
- Our store is located next to the post office on Main Street.
- Many customers prefer to shop online during the holiday season.
- Our employees receive training on new products every month.
= Dẫn sang các mặt hàng không được trả.
? _ | vocab.adjective |
* convenient
- difficult
- expensive
- crowded
= "thuận tiện".
? _ | vocab.adjective |
* loyal
- recent
- careful
- final
= "khách hàng trung thành".
~ receipt, exception

@p6_f_003 p=6 d=4 t=hr
# email | To: New Employees | From: Training Coordinator | Subject: Orientation
Welcome to Norwood Insurance!

Your orientation will be held on Monday, September 8, from 9 A.M. to 4 P.M. During the day, you will learn about company policies, meet your department managers, and [[1]] your employee ID card.

Please bring a photo ID and your signed employment contract. [[2]]

Lunch will be provided in the cafeteria. If you have any dietary [[3]], please let me know by Thursday. We look forward to [[4]] you.

Ellen Shaw
Training Coordinator
tr: Chào mừng đến Norwood Insurance!
tr: Buổi định hướng vào thứ Hai 8/9, 9:00–16:00. Trong ngày bạn sẽ tìm hiểu chính sách công ty, gặp quản lý bộ phận và nhận thẻ nhân viên.
tr: Vui lòng mang giấy tờ có ảnh và hợp đồng lao động đã ký. Nếu chưa ký, bạn có thể ký vào buổi sáng.
tr: Bữa trưa ở căng tin. Nếu có yêu cầu ăn uống đặc biệt, báo tôi trước thứ Năm. Chúng tôi mong được gặp bạn.
? _ | vocab.verb |
* receive
- deliver
- design
- lose
= "nhận thẻ".
? _ | reading.sentence_insertion | d=4
* If you have not signed it yet, you can do so that morning.
- Norwood Insurance has offices in twelve cities across the region.
- The cafeteria is closed on weekends and public holidays.
- Your first paycheck will be deposited at the end of the month.
= Nói tiếp về hợp đồng.
? _ | vocab.noun |
* requirements
- locations
- purchases
- schedules
= "yêu cầu ăn uống".
? _ | grammar.gerund_infinitive |
* meeting
- meet
- met
- to meet
= look forward to + V-ing.
~ orientation, dietary

@p6_f_004 p=6 d=3 t=travel
# advertisement | Mountain View Lodge
Mountain View Lodge — Winter Special

Escape to the mountains this winter! Book two nights at Mountain View Lodge and get the third night [[1]].

Our cozy rooms feature fireplaces and stunning views. Guests can enjoy our heated pool, spa, and restaurant, [[2]] serves local dishes. [[3]]

This offer is valid from December 1 to February 28. Rooms fill up [[4]], so book early at mountainviewlodge.com.
tr: Mountain View Lodge — Ưu đãi mùa đông
tr: Hãy lên núi mùa đông này! Đặt hai đêm được miễn phí đêm thứ ba.
tr: Phòng ấm cúng có lò sưởi và cảnh đẹp. Khách có thể dùng hồ bơi nước nóng, spa và nhà hàng phục vụ món địa phương. Khu trượt tuyết chỉ cách năm phút.
tr: Ưu đãi từ 1/12 đến 28/2. Phòng kín nhanh, hãy đặt sớm.
? _ | vocab.adjective |
* free
- full
- late
- busy
= "miễn phí".
? _ | grammar.relative_clause |
* which
- who
- whose
- where
= Thay "restaurant", làm chủ ngữ → which.
? _ | reading.sentence_insertion | d=4
* The ski area is just five minutes away.
- The lodge was sold to a new owner three years ago.
- Summer prices are usually lower than winter prices.
- Guests should check out before eleven o'clock in the morning.
= Thêm tiện ích hấp dẫn.
? _ | grammar.word_form |
* quickly
- quick
- quickness
- quicker
= Bổ nghĩa động từ → trạng từ.
~ fireplace, valid

@p6_f_005 p=6 d=4 t=finance
# memo | MEMO | To: All Staff | From: Accounting | Re: Expense reports
MEMO

Starting next month, all expense reports must be submitted through our new online system. Paper forms will no longer be [[1]].

To submit a report, upload photos of your receipts and enter the amount for each item. [[2]] Reports submitted by the 5th of the month will be paid with that month's salary.

[[3]] you have questions about the new system, please attend one of the training sessions next week. A schedule will be sent [[4]].
tr: Bản ghi nhớ
tr: Từ tháng sau mọi báo cáo chi phí phải nộp qua hệ thống trực tuyến mới. Mẫu giấy sẽ không còn được chấp nhận.
tr: Để nộp, tải ảnh biên lai và nhập số tiền từng khoản. Quản lý của bạn sẽ duyệt báo cáo. Báo cáo nộp trước ngày 5 được thanh toán cùng lương tháng đó.
tr: Nếu có thắc mắc, vui lòng dự một buổi đào tạo tuần tới. Lịch sẽ được gửi sớm.
? _ | vocab.verb |
* accepted
- written
- printed
- designed
= "không còn được chấp nhận".
? _ | reading.sentence_insertion | d=4
* Your manager will then approve the report.
- The accounting department moved to the fourth floor last year.
- Most employees travel to client offices at least once a month.
- Our company's fiscal year ends on the last day of June.
= Bước tiếp theo sau khi nộp.
? _ | grammar.adverb_clause |
* If
- Unless
- Although
- Whereas
= Điều kiện → If.
? _ | grammar.time_adverb |
* shortly
- recently
- already
- formerly
= "sớm".
~ expense report, approve

@p6_f_006 p=6 d=3 t=events
# email | To: Members | From: Westside Photography Club | Subject: Annual exhibition
Dear Members,

Our annual photo exhibition will be held at the Westside Library from November 3 to 30. We invite all members to [[1]] up to three photographs.

Photos must be printed and framed. [[2]] Please drop off your work at the library's front desk by October 25.

An opening reception will take place on November 3 at 6 P.M. Family and friends are welcome to [[3]]. We hope to see your work [[4]] the walls!

Westside Photography Club
tr: Gửi thành viên,
tr: Triển lãm ảnh thường niên tại thư viện Westside từ 3/11 đến 30/11. Mời thành viên gửi tối đa ba ảnh.
tr: Ảnh phải in và đóng khung. Mỗi ảnh nên có nhãn ghi tên và tiêu đề. Nộp tại quầy thư viện trước 25/10.
tr: Tiệc khai mạc 3/11 lúc 18:00. Gia đình và bạn bè được chào đón tham dự. Mong thấy tác phẩm của bạn trên tường!
? _ | vocab.verb |
* submit
- purchase
- remove
- borrow
= "gửi ảnh".
? _ | reading.sentence_insertion | d=4
* Each photo should include a label with your name and its title.
- The library will be closed for the holidays in late December.
- Digital cameras have become much cheaper in recent years.
- Our club was founded by a group of local teachers in 1990.
= Yêu cầu thêm về ảnh.
? _ | vocab.verb |
* attend
- apply
- pay
- leave
= "tham dự".
? _ | grammar.preposition |
* on
- in
- at
- over
= "trên tường" → on the walls.
~ exhibition, reception

@p6_f_007 p=6 d=4 t=technology
# article | App Helps Commuters
App Helps Commuters Save Time

A new mobile app called RideSmart is helping commuters in Clayton City [[1]] the fastest way to get to work. The app combines bus, train, and bike-sharing information in one place.

Users simply enter their destination, and the app suggests the best route based on current traffic. [[2]]

Since its launch in March, RideSmart has been downloaded more than 50,000 times. The city plans to [[3]] the app to include taxi services next year. [[4]] users say the app has cut their travel time by up to 20 minutes.
tr: Ứng dụng RideSmart giúp người đi làm ở Clayton City tìm đường nhanh nhất. Ứng dụng gộp thông tin xe buýt, tàu và xe đạp chia sẻ.
tr: Người dùng nhập điểm đến, ứng dụng gợi ý tuyến tốt nhất theo giao thông hiện tại. Nó cũng cảnh báo khi có chậm trễ.
tr: Từ khi ra mắt tháng Ba, RideSmart đã được tải hơn 50.000 lần. Thành phố dự định mở rộng ứng dụng thêm dịch vụ taxi năm tới. Nhiều người dùng cho biết thời gian di chuyển giảm tới 20 phút.
? _ | vocab.verb |
* find
- sell
- avoid
- build
= "tìm đường nhanh nhất".
? _ | reading.sentence_insertion | d=4
* It also sends alerts when there are delays.
- Clayton City was founded more than two hundred years ago.
- Bike-sharing stations are painted blue and white.
- Train tickets became more expensive last winter.
= Thêm tính năng.
? _ | vocab.verb |
* expand
- reduce
- cancel
- delay
= "mở rộng thêm taxi".
? _ | grammar.word_form |
* Many
- Much
- Every
- Each
= Danh từ đếm được số nhiều → Many.
~ commuter, alert

@p6_f_008 p=6 d=3 t=dining
# notice | Cafeteria Notice
Cafeteria Notice

Starting Monday, the employee cafeteria will offer a new salad bar. Employees can choose from more than 20 fresh [[1]], including vegetables, grains, and proteins.

Salads are priced by weight at $1 per 100 grams. [[2]]

To reduce waste, we encourage employees to bring their own containers. Those who do will receive a 10 percent [[3]]. We hope you enjoy these healthy new [[4]].
tr: Thông báo căng tin
tr: Từ thứ Hai căng tin có quầy salad mới. Nhân viên chọn từ hơn 20 nguyên liệu tươi gồm rau, ngũ cốc và đạm.
tr: Salad tính theo cân, 1 đô mỗi 100 gam. Nước sốt miễn phí.
tr: Để giảm rác, khuyến khích nhân viên mang hộp riêng. Ai mang sẽ được giảm 10%. Mong bạn thích các lựa chọn lành mạnh mới.
? _ | vocab.noun |
* ingredients
- customers
- recipes
- kitchens
= "nguyên liệu".
? _ | reading.sentence_insertion | d=4
* Dressings are included at no extra cost.
- The cafeteria was renovated three years ago at great expense.
- Employees may park in Lot C on weekends only.
- The company will hire new staff for its sales department.
= Thông tin giá liên quan.
? _ | vocab.noun |
* discount
- receipt
- delivery
- charge
= "giảm 10%".
? _ | vocab.noun |
* options
- problems
- policies
- schedules
= "các lựa chọn".
~ salad bar, container

@p6_f_009 p=6 d=4 t=shipping
# email | To: Mr. Jonas Weber | From: FastFreight Logistics | Subject: Delivery update
Dear Mr. Weber,

Your shipment (tracking number FF-58210) was [[1]] to arrive on April 14. Unfortunately, it has been delayed due to severe weather at our distribution center.

We now expect delivery on April 16. [[2]]

We sincerely apologize for the delay. As a gesture of goodwill, we will [[3]] the shipping fee for this order. Please contact us if you have any [[4]] concerns.

FastFreight Customer Service
tr: Gửi ông Weber,
tr: Lô hàng (mã FF-58210) dự kiến đến ngày 14/4. Rất tiếc bị trễ do thời tiết xấu ở trung tâm phân phối.
tr: Nay dự kiến giao 16/4. Ông có thể theo dõi lô hàng trên website của chúng tôi.
tr: Thành thật xin lỗi vì sự chậm trễ. Để thể hiện thiện chí, chúng tôi sẽ hoàn phí vận chuyển đơn này. Vui lòng liên hệ nếu có thắc mắc khác.
? _ | vocab.verb |
* scheduled
- delivered
- requested
- ordered
= "được dự kiến".
? _ | reading.sentence_insertion | d=4
* You can track the shipment on our Web site.
- Our distribution center employs more than five hundred people.
- Severe weather is common in this region during the summer.
- FastFreight was named the best shipping company last year.
= Thông tin hữu ích khi trễ.
? _ | vocab.verb |
* refund
- increase
- charge
- calculate
= "hoàn phí".
? _ | vocab.adjective |
* further
- earlier
- previous
- formal
= "thắc mắc khác/thêm".
~ shipment, goodwill

@p6_f_010 p=6 d=4 t=education
# letter | Letter to parents
Dear Parents,

Greenfield Elementary School will hold its annual science fair on Friday, March 21. Students in grades 3 through 5 are [[1]] to participate.

Projects can be completed individually or in pairs. [[2]] Students must register their projects with their teacher by February 28.

Parents are invited to view the projects from 2 to 4 P.M. Prizes will be [[3]] in each grade. Thank you for supporting your child's [[4]] in science.

Sincerely,
Dr. Helen Brooks, Principal
tr: Kính gửi phụ huynh,
tr: Trường tiểu học Greenfield tổ chức hội chợ khoa học thường niên thứ Sáu 21/3. Học sinh lớp 3–5 được khuyến khích tham gia.
tr: Dự án làm cá nhân hoặc theo cặp. Giáo viên sẵn sàng giúp đỡ chọn đề tài. Học sinh phải đăng ký dự án với giáo viên trước 28/2.
tr: Phụ huynh được mời xem dự án 14:00–16:00. Giải thưởng được trao ở mỗi khối lớp. Cảm ơn quý vị ủng hộ sự quan tâm khoa học của con em.
? _ | vocab.verb |
* encouraged
- prevented
- required
- refused
= "được khuyến khích".
? _ | reading.sentence_insertion | d=4
* Teachers are available to help students choose a topic.
- The school library will be closed for renovation in July.
- Lunch prices in the cafeteria will increase slightly next year.
- School buses leave the parking lot at 3:15 every afternoon.
= Hỗ trợ cho dự án.
? _ | vocab.verb |
* awarded
- purchased
- returned
- borrowed
= "trao giải".
? _ | vocab.noun |
* interest
- payment
- schedule
- absence
= "sự quan tâm".
~ science fair, principal
