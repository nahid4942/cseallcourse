import { useState, useRef } from "react";

// ── Palette ──────────────────────────────────────────────────────────────────
// Deep teal (#0B4F6C) + warm amber (#F5A623) + off-white (#F8F9FA)
// Body: Inter; accent display: Georgia serif for the logo mark

const COLORS = {
  primary: "#0B4F6C",
  accent: "#F5A623",
  light: "#E8F4F8",
  text: "#1A2B35",
  muted: "#6B8A9A",
  white: "#FFFFFF",
  border: "#D0E4ED",
  success: "#2ECC71",
  danger: "#E74C3C",
};

// ── Helpers ──────────────────────────────────────────────────────────────────
const pad = (n) => String(n).padStart(2, "0");
const today = () => {
  const d = new Date();
  return `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())}`;
};
const fmtDate = (iso) => {
  if (!iso) return "—";
  const d = new Date(iso + "T00:00:00");
  return d.toLocaleDateString("en-GB", { day: "2-digit", month: "short", year: "2-digit" }).replace(/ /g, " ");
};
const fmtDateTime = (iso, time) => {
  if (!iso) return "—";
  return `${fmtDate(iso)}, ${time || "00:00"}`;
};
const ticketNum = () => Math.floor(1000000000000 + Math.random() * 9000000000000).toString();
const pnr = () => {
  const chars = "ABCDEFGHJKLMNPQRSTUVWXYZ";
  return Array.from({ length: 6 }, () => chars[Math.floor(Math.random() * chars.length)]).join("");
};

// ── Logo ─────────────────────────────────────────────────────────────────────
const Logo = ({ size = 1 }) => (
  <div style={{ display: "flex", alignItems: "center", gap: 10 * size }}>
    <div style={{
      width: 44 * size, height: 44 * size, borderRadius: 10 * size,
      background: `linear-gradient(135deg, ${COLORS.primary} 0%, #1A7FA6 100%)`,
      display: "flex", alignItems: "center", justifyContent: "center",
      boxShadow: `0 2px 8px rgba(11,79,108,0.3)`,
      flexShrink: 0,
    }}>
      <svg width={26 * size} height={26 * size} viewBox="0 0 26 26" fill="none">
        {/* Backpack icon */}
        <rect x="6" y="8" width="14" height="14" rx="3" fill="white" opacity="0.9"/>
        <path d="M10 8V6C10 4.9 10.9 4 12 4H14C15.1 4 16 4.9 16 6V8" stroke="white" strokeWidth="1.8" fill="none"/>
        <line x1="13" y1="11" x2="13" y2="18" stroke={COLORS.primary} strokeWidth="1.5"/>
        <line x1="10" y1="14.5" x2="16" y2="14.5" stroke={COLORS.primary} strokeWidth="1.5"/>
        {/* Globe arc */}
        <path d="M3 13 Q8 7 13 13 Q18 19 23 13" stroke={COLORS.accent} strokeWidth="1.5" fill="none" strokeLinecap="round"/>
      </svg>
    </div>
    <div>
      <div style={{ fontFamily: "Georgia, serif", fontWeight: "700", fontSize: 20 * size, color: COLORS.primary, letterSpacing: -0.5, lineHeight: 1 }}>
        BackpackerGo
      </div>
      <div style={{ fontFamily: "Inter, sans-serif", fontSize: 9 * size, color: COLORS.accent, letterSpacing: 2, textTransform: "uppercase", fontWeight: 600 }}>
        Your Journey, Your Way
      </div>
    </div>
  </div>
);

// ── FORM SECTION ─────────────────────────────────────────────────────────────
const Label = ({ children }) => (
  <label style={{ display: "block", fontSize: 11, fontWeight: 700, color: COLORS.muted, textTransform: "uppercase", letterSpacing: 1, marginBottom: 4 }}>
    {children}
  </label>
);

const Input = ({ value, onChange, placeholder, type = "text", style = {} }) => (
  <input
    type={type}
    value={value}
    onChange={onChange}
    placeholder={placeholder}
    style={{
      width: "100%", padding: "9px 12px", borderRadius: 8,
      border: `1.5px solid ${COLORS.border}`, fontSize: 14,
      color: COLORS.text, background: COLORS.white,
      outline: "none", fontFamily: "Inter, sans-serif",
      boxSizing: "border-box", transition: "border-color 0.15s",
      ...style,
    }}
    onFocus={e => e.target.style.borderColor = COLORS.primary}
    onBlur={e => e.target.style.borderColor = COLORS.border}
  />
);

const Select = ({ value, onChange, children, style = {} }) => (
  <select
    value={value}
    onChange={onChange}
    style={{
      width: "100%", padding: "9px 12px", borderRadius: 8,
      border: `1.5px solid ${COLORS.border}`, fontSize: 14,
      color: COLORS.text, background: COLORS.white,
      outline: "none", fontFamily: "Inter, sans-serif",
      boxSizing: "border-box", cursor: "pointer",
      ...style,
    }}
  >
    {children}
  </select>
);

const FormSection = ({ title, children }) => (
  <div style={{ marginBottom: 24 }}>
    <div style={{
      fontSize: 12, fontWeight: 800, textTransform: "uppercase", letterSpacing: 1.5,
      color: COLORS.primary, marginBottom: 14, paddingBottom: 8,
      borderBottom: `2px solid ${COLORS.light}`,
      display: "flex", alignItems: "center", gap: 8,
    }}>
      {title}
    </div>
    <div style={{ display: "grid", gap: 12 }}>
      {children}
    </div>
  </div>
);

const Row = ({ children, cols = 2 }) => (
  <div style={{ display: "grid", gridTemplateColumns: `repeat(${cols}, 1fr)`, gap: 12 }}>
    {children}
  </div>
);

// ── TICKET PREVIEW ────────────────────────────────────────────────────────────
const TicketSection = ({ label, value, muted = false }) => (
  <div>
    <div style={{ fontSize: 10, fontWeight: 700, textTransform: "uppercase", letterSpacing: 1, color: muted ? "rgba(255,255,255,0.5)" : COLORS.muted, marginBottom: 2 }}>{label}</div>
    <div style={{ fontSize: 14, fontWeight: 600, color: muted ? "rgba(255,255,255,0.9)" : COLORS.text }}>{value || "—"}</div>
  </div>
);

const FlightCard = ({ leg, leg: {
  airline, flightNo, aircraft, origin, originCode, dest, destCode,
  depDate, depTime, arrDate, arrTime, duration, terminal, arrTerminal,
  checkinOpens, checkinTime, status, baggage, seatClass, seatNo
}, idx }) => (
  <div style={{
    border: `1.5px solid ${COLORS.border}`, borderRadius: 12, overflow: "hidden", marginBottom: 12,
  }}>
    {/* Leg header */}
    <div style={{ background: COLORS.light, padding: "10px 16px", display: "flex", justifyContent: "space-between", alignItems: "center" }}>
      <div style={{ fontSize: 12, fontWeight: 700, color: COLORS.primary }}>
        Leg {idx + 1} · {originCode} → {destCode} · {airline} {flightNo}
      </div>
      <div style={{ fontSize: 11, color: COLORS.muted }}>Duration: {duration || "—"}</div>
    </div>

    <div style={{ padding: "14px 16px" }}>
      {/* Route */}
      <div style={{ display: "flex", alignItems: "center", gap: 12, marginBottom: 14 }}>
        <div style={{ textAlign: "left", flex: 1 }}>
          <div style={{ fontSize: 26, fontWeight: 800, color: COLORS.primary, letterSpacing: -1 }}>{originCode || "???"}
          </div>
          <div style={{ fontSize: 12, color: COLORS.text, fontWeight: 600 }}>{origin || "Origin"}</div>
          <div style={{ fontSize: 11, color: COLORS.muted }}>Terminal: {terminal || "—"}</div>
        </div>
        <div style={{ flex: 2, display: "flex", flexDirection: "column", alignItems: "center" }}>
          <div style={{ fontSize: 11, color: COLORS.muted, marginBottom: 4 }}>{duration || "·····"}</div>
          <div style={{ width: "100%", display: "flex", alignItems: "center", gap: 4 }}>
            <div style={{ flex: 1, height: 1, background: COLORS.border }} />
            <div style={{ width: 8, height: 8, borderRadius: "50%", background: COLORS.accent }} />
            <div style={{ flex: 1, height: 1, background: COLORS.border }} />
          </div>
          <div style={{ fontSize: 10, color: COLORS.muted, marginTop: 4 }}>{aircraft || ""}</div>
        </div>
        <div style={{ textAlign: "right", flex: 1 }}>
          <div style={{ fontSize: 26, fontWeight: 800, color: COLORS.primary, letterSpacing: -1 }}>{destCode || "???"}</div>
          <div style={{ fontSize: 12, color: COLORS.text, fontWeight: 600 }}>{dest || "Destination"}</div>
          <div style={{ fontSize: 11, color: COLORS.muted }}>Terminal: {arrTerminal || "—"}</div>
        </div>
      </div>

      {/* Details grid */}
      <div style={{ display: "grid", gridTemplateColumns: "repeat(4, 1fr)", gap: 10, background: COLORS.light, borderRadius: 8, padding: "10px 12px" }}>
        <TicketSection label="Departure" value={fmtDateTime(depDate, depTime)} />
        <TicketSection label="Arrival" value={fmtDateTime(arrDate, arrTime)} />
        <TicketSection label="Check-in Opens" value={checkinOpens ? fmtDateTime(checkinOpens, checkinTime) : "—"} />
        <TicketSection label="Status" value={
          <span style={{ color: status === "Confirmed" ? COLORS.success : COLORS.accent, fontWeight: 700 }}>{status || "—"}</span>
        } />
      </div>

      {/* Badges */}
      <div style={{ display: "flex", gap: 8, marginTop: 10, flexWrap: "wrap" }}>
        {[
          { label: `Class: ${seatClass || "Economy"}`, icon: "🪑" },
          { label: `Seat: ${seatNo || "Not assigned"}`, icon: "💺" },
          { label: `Baggage: ${baggage || "—"} kg`, icon: "🧳" },
        ].map(({ label, icon }) => (
          <div key={label} style={{
            display: "inline-flex", alignItems: "center", gap: 5,
            background: COLORS.white, border: `1px solid ${COLORS.border}`,
            borderRadius: 20, padding: "4px 10px", fontSize: 12, color: COLORS.text,
          }}>
            <span>{icon}</span> {label}
          </div>
        ))}
      </div>
    </div>
  </div>
);

// ── TICKET DOCUMENT ───────────────────────────────────────────────────────────
const TicketDocument = ({ data, ticketId, pnrCode, issuedDate }) => {
  const totalBeforeDiscount = parseFloat(data.baseFare || 0) + parseFloat(data.taxes || 0) + parseFloat(data.convenienceFee || 0) + parseFloat(data.otherFees || 0);
  const total = totalBeforeDiscount - parseFloat(data.discount || 0) - parseFloat(data.couponDiscount || 0);

  return (
    <div id="ticket-doc" style={{
      fontFamily: "Inter, Arial, sans-serif",
      background: COLORS.white, color: COLORS.text,
      maxWidth: 860, margin: "0 auto",
      border: `1px solid ${COLORS.border}`, borderRadius: 16,
      overflow: "hidden", boxShadow: "0 8px 32px rgba(11,79,108,0.1)",
    }}>
      {/* Header */}
      <div style={{
        background: `linear-gradient(135deg, ${COLORS.primary} 0%, #1A7FA6 100%)`,
        padding: "24px 32px", display: "flex", justifyContent: "space-between", alignItems: "flex-start",
      }}>
        <Logo size={1} />
        <div style={{ textAlign: "right" }}>
          <div style={{ fontSize: 11, color: "rgba(255,255,255,0.6)", textTransform: "uppercase", letterSpacing: 1 }}>Ticket Number</div>
          <div style={{ fontSize: 18, fontWeight: 800, color: COLORS.white, letterSpacing: 1 }}>{ticketId}</div>
          <div style={{ fontSize: 12, color: "rgba(255,255,255,0.7)", marginTop: 4 }}>Issued: {fmtDate(issuedDate)}</div>
        </div>
      </div>

      {/* Amber strip */}
      <div style={{ background: COLORS.accent, padding: "10px 32px", display: "flex", justifyContent: "space-between", alignItems: "center" }}>
        <div style={{ fontWeight: 800, fontSize: 13, color: COLORS.primary }}>
          RESERVATION: <span style={{ letterSpacing: 2 }}>{pnrCode}</span>
        </div>
        <div style={{ fontSize: 12, color: COLORS.primary, fontWeight: 600 }}>
          Issued by: {data.issuedBy || "BackpackerGo"} · IATA: {data.iata || "—"} · MoCAT: {data.mocat || "—"}
        </div>
      </div>

      {/* Passenger */}
      <div style={{ padding: "20px 32px", borderBottom: `1px solid ${COLORS.border}`, display: "flex", gap: 32 }}>
        <div style={{ flex: 1 }}>
          <div style={{ fontSize: 11, fontWeight: 700, textTransform: "uppercase", letterSpacing: 1, color: COLORS.muted }}>Passenger</div>
          <div style={{ fontSize: 20, fontWeight: 800, color: COLORS.primary, marginTop: 2 }}>
            {data.passengerTitle} {data.passengerName || "—"}
          </div>
          <div style={{ fontSize: 12, color: COLORS.muted, marginTop: 2 }}>
            {data.passengerType || "Adult"} · Passport: {data.passport || "—"}
          </div>
        </div>
        <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: "8px 24px", alignItems: "start" }}>
          <TicketSection label="Contact" value={data.contactPhone || "—"} />
          <TicketSection label="Email" value={data.contactEmail || "—"} />
          <TicketSection label="Nationality" value={data.nationality || "—"} />
          <TicketSection label="Date of Birth" value={fmtDate(data.dob) || "—"} />
        </div>
      </div>

      {/* Check-in timeline */}
      <div style={{ padding: "16px 32px", borderBottom: `1px solid ${COLORS.border}`, background: "#FAFCFD" }}>
        <div style={{ display: "flex", gap: 0 }}>
          {[
            { icon: "🖥", label: "Check in online", sub: "Up to 3hrs before" },
            { icon: "🧳", label: "Drop baggage", sub: "90 min before" },
            { icon: "🔐", label: "Go through security", sub: "60 min before" },
            { icon: "🚪", label: "Reach gate", sub: "45 min before" },
          ].map((step, i, arr) => (
            <div key={i} style={{ flex: 1, display: "flex", alignItems: "center" }}>
              <div style={{ flex: 1, textAlign: "center" }}>
                <div style={{ fontSize: 20 }}>{step.icon}</div>
                <div style={{ fontSize: 11, fontWeight: 700, color: COLORS.primary, marginTop: 2 }}>{step.label}</div>
                <div style={{ fontSize: 10, color: COLORS.muted }}>{step.sub}</div>
              </div>
              {i < arr.length - 1 && (
                <div style={{ width: 24, height: 1, background: COLORS.border, flexShrink: 0 }} />
              )}
            </div>
          ))}
        </div>
      </div>

      {/* Itinerary */}
      <div style={{ padding: "20px 32px", borderBottom: `1px solid ${COLORS.border}` }}>
        <div style={{ fontSize: 13, fontWeight: 800, textTransform: "uppercase", letterSpacing: 1.5, color: COLORS.primary, marginBottom: 14 }}>
          ✈ Itinerary
        </div>
        {data.legs && data.legs.length > 0
          ? data.legs.map((leg, i) => <FlightCard key={i} leg={leg} idx={i} />)
          : <div style={{ color: COLORS.muted, fontSize: 13 }}>No flight legs added.</div>
        }
      </div>

      {/* Fare */}
      <div style={{ padding: "20px 32px", borderBottom: `1px solid ${COLORS.border}` }}>
        <div style={{ fontSize: 13, fontWeight: 800, textTransform: "uppercase", letterSpacing: 1.5, color: COLORS.primary, marginBottom: 14 }}>
          💳 Fare Breakdown
        </div>
        <table style={{ width: "100%", borderCollapse: "collapse", fontSize: 14 }}>
          <tbody>
            {[
              { label: `${data.passengerType || "Adult"} × 1 — Base Fare`, val: data.baseFare },
              { label: "Taxes & Fees", val: data.taxes },
              { label: "Convenience Fee", val: data.convenienceFee },
              { label: "Other Fees", val: data.otherFees },
            ].map(({ label, val }) => val ? (
              <tr key={label} style={{ borderBottom: `1px solid ${COLORS.border}` }}>
                <td style={{ padding: "8px 0", color: COLORS.text }}>{label}</td>
                <td style={{ padding: "8px 0", textAlign: "right", fontWeight: 600 }}>{data.currency} {parseFloat(val).toLocaleString()}</td>
              </tr>
            ) : null)}
            {data.discount > 0 && (
              <tr style={{ borderBottom: `1px solid ${COLORS.border}` }}>
                <td style={{ padding: "8px 0", color: COLORS.danger }}>Discount</td>
                <td style={{ padding: "8px 0", textAlign: "right", color: COLORS.danger, fontWeight: 600 }}>− {data.currency} {parseFloat(data.discount).toLocaleString()}</td>
              </tr>
            )}
            {data.couponDiscount > 0 && (
              <tr style={{ borderBottom: `1px solid ${COLORS.border}` }}>
                <td style={{ padding: "8px 0", color: COLORS.danger }}>Coupon Discount</td>
                <td style={{ padding: "8px 0", textAlign: "right", color: COLORS.danger, fontWeight: 600 }}>− {data.currency} {parseFloat(data.couponDiscount).toLocaleString()}</td>
              </tr>
            )}
            <tr>
              <td style={{ padding: "12px 0 8px", fontWeight: 800, fontSize: 16, color: COLORS.primary }}>Final Price</td>
              <td style={{ padding: "12px 0 8px", textAlign: "right", fontWeight: 800, fontSize: 18, color: COLORS.primary }}>
                {data.currency} {isNaN(total) ? "—" : total.toLocaleString()}
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      {/* Notes */}
      {data.notes && (
        <div style={{ padding: "16px 32px", borderBottom: `1px solid ${COLORS.border}`, background: "#FFFBF0" }}>
          <div style={{ fontSize: 12, fontWeight: 700, textTransform: "uppercase", letterSpacing: 1, color: COLORS.accent, marginBottom: 6 }}>Special Notes</div>
          <div style={{ fontSize: 13, color: COLORS.text, lineHeight: 1.6 }}>{data.notes}</div>
        </div>
      )}

      {/* Policies */}
      <div style={{ padding: "20px 32px", borderBottom: `1px solid ${COLORS.border}`, display: "grid", gridTemplateColumns: "1fr 1fr", gap: 24 }}>
        <div>
          <div style={{ fontSize: 12, fontWeight: 700, textTransform: "uppercase", letterSpacing: 1, color: COLORS.primary, marginBottom: 8 }}>Requirements</div>
          {["Valid passport required (min. 6 months validity)", "Arrive at airport 3 hours before departure", "Check visa requirements for destination"].map(r => (
            <div key={r} style={{ fontSize: 12, color: COLORS.text, marginBottom: 4, display: "flex", gap: 6 }}>
              <span style={{ color: COLORS.accent }}>·</span> {r}
            </div>
          ))}
        </div>
        <div>
          <div style={{ fontSize: 12, fontWeight: 700, textTransform: "uppercase", letterSpacing: 1, color: COLORS.primary, marginBottom: 8 }}>Service Charges</div>
          {["Date change fee: BDT 500/ticket", "Refund charge: BDT 1,500/ticket", "Convenience fee is non-refundable"].map(r => (
            <div key={r} style={{ fontSize: 12, color: COLORS.text, marginBottom: 4, display: "flex", gap: 6 }}>
              <span style={{ color: COLORS.accent }}>·</span> {r}
            </div>
          ))}
        </div>
      </div>

      {/* Footer */}
      <div style={{ background: COLORS.primary, padding: "16px 32px", display: "flex", justifyContent: "space-between", alignItems: "center" }}>
        <div style={{ fontSize: 11, color: "rgba(255,255,255,0.6)" }}>
          © BackpackerGo. All rights reserved. · support@backpackergo.com · +880-1800-BPGO
        </div>
        <div style={{ fontSize: 11, color: "rgba(255,255,255,0.6)" }}>Ticket #: {ticketId}</div>
      </div>
    </div>
  );
};

// ── EMPTY LEG ────────────────────────────────────────────────────────────────
const emptyLeg = () => ({
  airline: "", flightNo: "", aircraft: "", origin: "", originCode: "",
  dest: "", destCode: "", depDate: "", depTime: "", arrDate: "", arrTime: "",
  duration: "", terminal: "", arrTerminal: "", checkinOpens: "", checkinTime: "",
  status: "Confirmed", baggage: "30", seatClass: "Economy", seatNo: "",
});

// ── MAIN APP ─────────────────────────────────────────────────────────────────
export default function App() {
  const [view, setView] = useState("form"); // "form" | "preview"
  const [ticketId] = useState(ticketNum);
  const [pnrCode, setPnrCode] = useState(pnr());
  const [issuedDate] = useState(today);

  const [data, setData] = useState({
    passengerTitle: "MR",
    passengerName: "",
    passengerType: "Adult",
    passport: "",
    dob: "",
    nationality: "",
    contactPhone: "",
    contactEmail: "",
    issuedBy: "BackpackerGo",
    iata: "",
    mocat: "",
    currency: "BDT",
    baseFare: "",
    taxes: "",
    convenienceFee: "",
    otherFees: "",
    discount: "",
    couponDiscount: "",
    notes: "",
    legs: [emptyLeg()],
  });

  const set = (k) => (e) => setData((d) => ({ ...d, [k]: e.target.value }));
  const setLeg = (i, k) => (e) => {
    const legs = [...data.legs];
    legs[i] = { ...legs[i], [k]: e.target.value };
    setData((d) => ({ ...d, legs }));
  };
  const addLeg = () => setData((d) => ({ ...d, legs: [...d.legs, emptyLeg()] }));
  const removeLeg = (i) => setData((d) => ({ ...d, legs: d.legs.filter((_, j) => j !== i) }));

  return (
    <div style={{ minHeight: "100vh", background: "#EEF6FA", fontFamily: "Inter, sans-serif" }}>
      {/* Top Nav */}
      <div style={{
        background: COLORS.primary, padding: "0 32px", height: 60,
        display: "flex", alignItems: "center", justifyContent: "space-between",
        boxShadow: "0 2px 12px rgba(11,79,108,0.3)",
      }}>
        <Logo size={0.85} />
        <div style={{ display: "flex", gap: 8 }}>
          {["form", "preview"].map((v) => (
            <button
              key={v}
              onClick={() => setView(v)}
              style={{
                padding: "8px 20px", borderRadius: 8, border: "none", cursor: "pointer",
                fontWeight: 700, fontSize: 13, fontFamily: "Inter, sans-serif",
                background: view === v ? COLORS.accent : "rgba(255,255,255,0.12)",
                color: view === v ? COLORS.primary : "rgba(255,255,255,0.8)",
                transition: "all 0.15s",
              }}
            >
              {v === "form" ? "✏️ Edit Ticket" : "🎫 Preview"}
            </button>
          ))}
        </div>
      </div>

      <div style={{ maxWidth: 1100, margin: "0 auto", padding: "28px 24px" }}>
        {view === "form" ? (
          <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: 24, alignItems: "start" }}>
            {/* ── LEFT PANEL ── */}
            <div style={{ background: COLORS.white, borderRadius: 16, padding: 24, boxShadow: "0 2px 12px rgba(11,79,108,0.07)" }}>

              <FormSection title="👤 Passenger Details">
                <Row cols={3}>
                  <div>
                    <Label>Title</Label>
                    <Select value={data.passengerTitle} onChange={set("passengerTitle")}>
                      {["MR","MRS","MS","MISS","DR","PROF"].map(t => <option key={t}>{t}</option>)}
                    </Select>
                  </div>
                  <div style={{ gridColumn: "span 2" }}>
                    <Label>Full Name (as in passport)</Label>
                    <Input value={data.passengerName} onChange={set("passengerName")} placeholder="NURUL AMIN MD" />
                  </div>
                </Row>
                <Row>
                  <div>
                    <Label>Passenger Type</Label>
                    <Select value={data.passengerType} onChange={set("passengerType")}>
                      {["Adult","Child","Infant"].map(t => <option key={t}>{t}</option>)}
                    </Select>
                  </div>
                  <div>
                    <Label>Passport Number</Label>
                    <Input value={data.passport} onChange={set("passport")} placeholder="A12345678" />
                  </div>
                </Row>
                <Row>
                  <div>
                    <Label>Date of Birth</Label>
                    <Input type="date" value={data.dob} onChange={set("dob")} />
                  </div>
                  <div>
                    <Label>Nationality</Label>
                    <Input value={data.nationality} onChange={set("nationality")} placeholder="Bangladeshi" />
                  </div>
                </Row>
                <Row>
                  <div>
                    <Label>Phone</Label>
                    <Input value={data.contactPhone} onChange={set("contactPhone")} placeholder="+880 1700 000000" />
                  </div>
                  <div>
                    <Label>Email</Label>
                    <Input value={data.contactEmail} onChange={set("contactEmail")} placeholder="traveller@email.com" />
                  </div>
                </Row>
              </FormSection>

              <FormSection title="🏢 Issuer Details">
                <Row cols={3}>
                  <div>
                    <Label>Issued By</Label>
                    <Input value={data.issuedBy} onChange={set("issuedBy")} placeholder="BackpackerGo" />
                  </div>
                  <div>
                    <Label>IATA No.</Label>
                    <Input value={data.iata} onChange={set("iata")} placeholder="42340012" />
                  </div>
                  <div>
                    <Label>MoCAT No.</Label>
                    <Input value={data.mocat} onChange={set("mocat")} placeholder="0012432" />
                  </div>
                </Row>
                <div>
                  <Label>Regenerate PNR</Label>
                  <div style={{ display: "flex", gap: 8 }}>
                    <Input value={pnrCode} onChange={e => setPnrCode(e.target.value)} placeholder="HEUBZA" />
                    <button onClick={() => setPnrCode(pnr())} style={{
                      padding: "0 14px", background: COLORS.light, border: `1.5px solid ${COLORS.border}`,
                      borderRadius: 8, cursor: "pointer", fontSize: 18, flexShrink: 0,
                    }}>↻</button>
                  </div>
                </div>
              </FormSection>

              <FormSection title="💰 Fare Information">
                <div>
                  <Label>Currency</Label>
                  <Select value={data.currency} onChange={set("currency")}>
                    {["BDT","USD","EUR","GBP","SAR","AED","INR","MYR","SGD"].map(c => <option key={c}>{c}</option>)}
                  </Select>
                </div>
                <Row>
                  <div>
                    <Label>Base Fare</Label>
                    <Input type="number" value={data.baseFare} onChange={set("baseFare")} placeholder="76600" />
                  </div>
                  <div>
                    <Label>Taxes & Fees</Label>
                    <Input type="number" value={data.taxes} onChange={set("taxes")} placeholder="19102" />
                  </div>
                </Row>
                <Row>
                  <div>
                    <Label>Convenience Fee</Label>
                    <Input type="number" value={data.convenienceFee} onChange={set("convenienceFee")} placeholder="1730" />
                  </div>
                  <div>
                    <Label>Other Fees</Label>
                    <Input type="number" value={data.otherFees} onChange={set("otherFees")} placeholder="0" />
                  </div>
                </Row>
                <Row>
                  <div>
                    <Label>Discount</Label>
                    <Input type="number" value={data.discount} onChange={set("discount")} placeholder="4596" />
                  </div>
                  <div>
                    <Label>Coupon Discount</Label>
                    <Input type="number" value={data.couponDiscount} onChange={set("couponDiscount")} placeholder="4596" />
                  </div>
                </Row>
              </FormSection>

              <FormSection title="📝 Special Notes">
                <textarea
                  value={data.notes}
                  onChange={set("notes")}
                  placeholder="Any special instructions, meal preferences, accessibility needs..."
                  rows={3}
                  style={{
                    width: "100%", padding: "9px 12px", borderRadius: 8,
                    border: `1.5px solid ${COLORS.border}`, fontSize: 14,
                    color: COLORS.text, fontFamily: "Inter, sans-serif",
                    resize: "vertical", outline: "none", boxSizing: "border-box",
                  }}
                />
              </FormSection>
            </div>

            {/* ── RIGHT PANEL — FLIGHTS ── */}
            <div>
              <div style={{ background: COLORS.white, borderRadius: 16, padding: 24, boxShadow: "0 2px 12px rgba(11,79,108,0.07)" }}>
                <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 16 }}>
                  <div style={{ fontSize: 12, fontWeight: 800, textTransform: "uppercase", letterSpacing: 1.5, color: COLORS.primary }}>
                    ✈ Flight Legs
                  </div>
                  <button onClick={addLeg} style={{
                    padding: "7px 16px", background: COLORS.primary, color: COLORS.white,
                    border: "none", borderRadius: 8, cursor: "pointer", fontSize: 12, fontWeight: 700,
                    fontFamily: "Inter, sans-serif",
                  }}>+ Add Leg</button>
                </div>

                {data.legs.map((leg, i) => (
                  <div key={i} style={{
                    border: `1.5px solid ${COLORS.border}`, borderRadius: 12, padding: 16, marginBottom: 16,
                    background: "#FAFCFD",
                  }}>
                    <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 12 }}>
                      <div style={{ fontSize: 13, fontWeight: 700, color: COLORS.primary }}>Leg {i + 1}</div>
                      {data.legs.length > 1 && (
                        <button onClick={() => removeLeg(i)} style={{
                          background: "none", border: "none", color: COLORS.danger, cursor: "pointer", fontSize: 13, fontWeight: 700,
                        }}>✕ Remove</button>
                      )}
                    </div>

                    <div style={{ display: "grid", gap: 10 }}>
                      <Row>
                        <div>
                          <Label>Airline Name</Label>
                          <Input value={leg.airline} onChange={setLeg(i, "airline")} placeholder="Biman Bangladesh Airlines" />
                        </div>
                        <div>
                          <Label>Flight Number</Label>
                          <Input value={leg.flightNo} onChange={setLeg(i, "flightNo")} placeholder="BG 537" />
                        </div>
                      </Row>
                      <div>
                        <Label>Aircraft Type</Label>
                        <Input value={leg.aircraft} onChange={setLeg(i, "aircraft")} placeholder="BOEING 787-9" />
                      </div>
                      <div style={{ borderBottom: `1px dashed ${COLORS.border}`, marginBottom: 4 }} />

                      <Row>
                        <div>
                          <Label>Origin City</Label>
                          <Input value={leg.origin} onChange={setLeg(i, "origin")} placeholder="Dhaka" />
                        </div>
                        <div>
                          <Label>Origin Code</Label>
                          <Input value={leg.originCode} onChange={setLeg(i, "originCode")} placeholder="DAC" style={{ textTransform: "uppercase" }} />
                        </div>
                      </Row>
                      <div>
                        <Label>Departure Terminal</Label>
                        <Input value={leg.terminal} onChange={setLeg(i, "terminal")} placeholder="Terminal 2" />
                      </div>
                      <Row>
                        <div>
                          <Label>Departure Date</Label>
                          <Input type="date" value={leg.depDate} onChange={setLeg(i, "depDate")} />
                        </div>
                        <div>
                          <Label>Departure Time</Label>
                          <Input type="time" value={leg.depTime} onChange={setLeg(i, "depTime")} />
                        </div>
                      </Row>
                      <div style={{ borderBottom: `1px dashed ${COLORS.border}`, marginBottom: 4 }} />

                      <Row>
                        <div>
                          <Label>Destination City</Label>
                          <Input value={leg.dest} onChange={setLeg(i, "dest")} placeholder="Madinah" />
                        </div>
                        <div>
                          <Label>Destination Code</Label>
                          <Input value={leg.destCode} onChange={setLeg(i, "destCode")} placeholder="MED" style={{ textTransform: "uppercase" }} />
                        </div>
                      </Row>
                      <div>
                        <Label>Arrival Terminal</Label>
                        <Input value={leg.arrTerminal} onChange={setLeg(i, "arrTerminal")} placeholder="Terminal H" />
                      </div>
                      <Row>
                        <div>
                          <Label>Arrival Date</Label>
                          <Input type="date" value={leg.arrDate} onChange={setLeg(i, "arrDate")} />
                        </div>
                        <div>
                          <Label>Arrival Time</Label>
                          <Input type="time" value={leg.arrTime} onChange={setLeg(i, "arrTime")} />
                        </div>
                      </Row>
                      <Row>
                        <div>
                          <Label>Duration</Label>
                          <Input value={leg.duration} onChange={setLeg(i, "duration")} placeholder="7h 35m" />
                        </div>
                        <div>
                          <Label>Status</Label>
                          <Select value={leg.status} onChange={setLeg(i, "status")}>
                            {["Confirmed","Waitlisted","Cancelled","On Request"].map(s => <option key={s}>{s}</option>)}
                          </Select>
                        </div>
                      </Row>
                      <Row>
                        <div>
                          <Label>Check-in Opens Date</Label>
                          <Input type="date" value={leg.checkinOpens} onChange={setLeg(i, "checkinOpens")} />
                        </div>
                        <div>
                          <Label>Check-in Opens Time</Label>
                          <Input type="time" value={leg.checkinTime} onChange={setLeg(i, "checkinTime")} />
                        </div>
                      </Row>
                      <Row cols={3}>
                        <div>
                          <Label>Class</Label>
                          <Select value={leg.seatClass} onChange={setLeg(i, "seatClass")}>
                            {["Economy","Business","First"].map(c => <option key={c}>{c}</option>)}
                          </Select>
                        </div>
                        <div>
                          <Label>Seat No.</Label>
                          <Input value={leg.seatNo} onChange={setLeg(i, "seatNo")} placeholder="14A" />
                        </div>
                        <div>
                          <Label>Baggage (kg)</Label>
                          <Input type="number" value={leg.baggage} onChange={setLeg(i, "baggage")} placeholder="30" />
                        </div>
                      </Row>
                    </div>
                  </div>
                ))}
              </div>

              {/* Generate button */}
              <button onClick={() => setView("preview")} style={{
                width: "100%", marginTop: 16, padding: "16px 0",
                background: `linear-gradient(135deg, ${COLORS.primary} 0%, #1A7FA6 100%)`,
                color: COLORS.white, border: "none", borderRadius: 12,
                fontWeight: 800, fontSize: 16, cursor: "pointer",
                fontFamily: "Inter, sans-serif", letterSpacing: 0.5,
                boxShadow: `0 4px 16px rgba(11,79,108,0.3)`, transition: "transform 0.1s",
              }}
                onMouseEnter={e => e.target.style.transform = "translateY(-1px)"}
                onMouseLeave={e => e.target.style.transform = "translateY(0)"}
              >
                🎫 Generate Ticket Preview
              </button>
            </div>
          </div>
        ) : (
          <div>
            <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 20 }}>
              <button onClick={() => setView("form")} style={{
                padding: "9px 20px", background: COLORS.white, color: COLORS.primary,
                border: `1.5px solid ${COLORS.border}`, borderRadius: 8,
                fontWeight: 700, fontSize: 13, cursor: "pointer", fontFamily: "Inter, sans-serif",
              }}>← Back to Edit</button>
              <button onClick={() => window.print()} style={{
                padding: "9px 20px", background: COLORS.accent, color: COLORS.primary,
                border: "none", borderRadius: 8,
                fontWeight: 700, fontSize: 13, cursor: "pointer", fontFamily: "Inter, sans-serif",
              }}>🖨️ Print / Save PDF</button>
            </div>
            <TicketDocument data={data} ticketId={ticketId} pnrCode={pnrCode} issuedDate={issuedDate} />
          </div>
        )}
      </div>

      <style>{`
        @import url('https://fonts.googleapis.com/css2?family=Inter:wght@400;600;700;800&display=swap');
        * { box-sizing: border-box; }
        @media print {
          body > div > div:first-child { display: none !important; }
          body > div > div:last-child > div:first-child { display: none !important; }
        }
      `}</style>
    </div>
  );
}