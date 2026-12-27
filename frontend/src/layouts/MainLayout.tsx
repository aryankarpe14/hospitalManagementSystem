import { useState } from 'react';
import { Link, useLocation } from 'react-router-dom';
import {
  Hospital,
  UserCheck,
  Users,
  Pill,
  Building,
  Microscope,
  Menu,
  BarChart3,
  X,
} from 'lucide-react';
import { motion, AnimatePresence } from 'framer-motion';

interface NavItem {
  name: string;
  href: string;
  icon: React.ElementType;
}

const navItems: NavItem[] = [
  { name: 'Dashboard', href: '/dashboard', icon: BarChart3 },
  { name: 'Patients', href: '/patients', icon: Hospital },
  { name: 'Doctors', href: '/doctors', icon: UserCheck },
  { name: 'Staff', href: '/staff', icon: Users },
  { name: 'Medicines', href: '/medicines', icon: Pill },
  { name: 'Facilities', href: '/facilities', icon: Building },
  { name: 'Lab Facilities', href: '/lab-facilities', icon: Microscope },
];

export default function MainLayout({ children }: { children: React.ReactNode }) {
  const [mobileSidebarOpen, setMobileSidebarOpen] = useState(false);
  const location = useLocation();

  const isActive = (href: string) => location.pathname === href;

  const navLinkClass = (href: string, mobile = false) =>
    `flex items-center gap-3 px-3 py-2.5 rounded-xl transition-all duration-200 ${
      isActive(href)
        ? 'bg-primary-100 text-primary-700 shadow-sm font-semibold'
        : 'text-slate-600 hover:bg-slate-100 hover:text-primary-600'
    }`;

  return (
    <div className="flex h-screen bg-gradient-to-br from-slate-50 to-slate-100 overflow-hidden">
      {/* Desktop Sidebar */}
      <aside className="hidden md:flex md:flex-col w-64 bg-white/80 backdrop-blur-sm border-r border-slate-200 shrink-0">
        <div className="p-6 border-b border-slate-200">
          <Link to="/" className="flex items-center gap-3">
            <div className="w-10 h-10 bg-gradient-to-br from-primary-500 to-secondary-500 rounded-xl flex items-center justify-center shrink-0">
              <Hospital className="w-6 h-6 text-white" />
            </div>
            <h1 className="text-2xl font-bold bg-gradient-to-r from-primary-600 to-secondary-600 bg-clip-text text-transparent">
              HealthTrack
            </h1>
          </Link>
        </div>
        <nav className="flex-1 overflow-y-auto p-4 space-y-2">
          {navItems.map((item) => {
            const Icon = item.icon;
            return (
              <Link
                key={item.name}
                to={item.href}
                className={navLinkClass(item.href)}
              >
                <Icon className="w-5 h-5 shrink-0" />
                <span className="font-medium truncate">{item.name}</span>
              </Link>
            );
          })}
        </nav>
      </aside>

      {/* Mobile Sidebar Drawer */}
      <AnimatePresence>
        {mobileSidebarOpen && (
          <motion.div
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            exit={{ opacity: 0 }}
            className="md:hidden fixed inset-0 z-50 bg-black/50 backdrop-blur-sm"
            onClick={() => setMobileSidebarOpen(false)}
          >
            <motion.div
              initial={{ x: -280 }}
              animate={{ x: 0 }}
              exit={{ x: -280 }}
              transition={{ type: 'tween', duration: 0.25 }}
              className="w-72 max-w-[85vw] bg-white h-full shadow-2xl flex flex-col"
              onClick={(e) => e.stopPropagation()}
            >
              <div className="p-5 border-b border-slate-200 flex items-center justify-between">
                <Link to="/" className="flex items-center gap-3" onClick={() => setMobileSidebarOpen(false)}>
                  <div className="w-9 h-9 bg-gradient-to-br from-primary-500 to-secondary-500 rounded-xl flex items-center justify-center shrink-0">
                    <Hospital className="w-5 h-5 text-white" />
                  </div>
                  <h1 className="text-xl font-bold bg-gradient-to-r from-primary-600 to-secondary-600 bg-clip-text text-transparent">
                    HealthTrack
                  </h1>
                </Link>
                <button
                  onClick={() => setMobileSidebarOpen(false)}
                  className="p-2 rounded-lg hover:bg-slate-100"
                  aria-label="Close menu"
                >
                  <X className="w-5 h-5 text-slate-500" />
                </button>
              </div>
              <nav className="flex-1 overflow-y-auto p-4 space-y-2">
                {navItems.map((item) => {
                  const Icon = item.icon;
                  return (
                    <Link
                      key={item.name}
                      to={item.href}
                      onClick={() => setMobileSidebarOpen(false)}
                      className={navLinkClass(item.href, true)}
                    >
                      <Icon className="w-5 h-5 shrink-0" />
                      <span className="font-medium truncate">{item.name}</span>
                    </Link>
                  );
                })}
              </nav>
            </motion.div>
          </motion.div>
        )}
      </AnimatePresence>

      {/* Main Content */}
      <div className="flex-1 flex flex-col overflow-hidden min-w-0">
        {/* Top Bar */}
        <header className="bg-white/80 backdrop-blur-sm border-b border-slate-200 px-4 md:px-6 h-16 flex items-center justify-between shrink-0">
          <button
            className="md:hidden p-2 rounded-xl hover:bg-slate-100 transition-colors"
            onClick={() => setMobileSidebarOpen(true)}
            aria-label="Toggle menu"
          >
            <Menu className="w-6 h-6 text-slate-600" />
          </button>

          <div className="flex-1 min-w-0 ml-2 md:ml-0">
            <h2 className="text-xl font-bold text-slate-900 truncate">
              {navItems.find((item) => item.href === location.pathname)?.name ?? 'HealthTrack'}
            </h2>
          </div>

          <div className="flex items-center gap-2 shrink-0">
            <button
              className="p-2 rounded-xl hover:bg-slate-100 transition-colors"
              aria-label="Notifications"
            >
              <BarChart3 className="w-5 h-5 text-slate-600" />
            </button>
          </div>
        </header>

        {/* Page Content */}
        <main className="flex-1 overflow-y-auto p-4 md:p-6">
          <motion.div
            key={location.pathname}
            initial={{ opacity: 0, y: 20 }}
            animate={{ opacity: 1, y: 0 }}
            exit={{ opacity: 0, y: -20 }}
            transition={{ duration: 0.2 }}
            className="h-full"
          >
            {children}
          </motion.div>
        </main>
      </div>
    </div>
  );
}